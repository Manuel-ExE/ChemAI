package com.chemai.learn.data.local

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.chemai.learn.chem.content.exam.ExamQuestionBank
import com.chemai.learn.chem.content.exam.QuestionIds
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.io.File
import java.sql.Connection
import java.sql.DriverManager

/**
 * Stage 6.2-D.3B migration tests: a populated schema-v3 database file is
 * created from the authentic v3 schema (exported from the pre-D.3B code,
 * committed under `schemas/` test resources), seeded with student records,
 * then opened through the production [ChemAiDatabase] with the production
 * `MIGRATION_3_4`. Room itself validates the migrated schema against the v4
 * identity hash on open, so a successful open plus DAO assertions prove the
 * migration end-to-end — no MigrationTestHelper/assets involvement.
 *
 * Runs under Robolectric on x86_64 (CI). On Linux/aarch64 Robolectric's
 * native SQLite runtime is unsupported; [RoomMigrationJdbcProofTest] covers
 * the same SQL and data preservation there.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35], manifest = Config.NONE)
class RoomMigrationV3ToV4Test {

    private fun seedV3(conn: Connection) {
        val q223 = QuestionIds.COLLISION_THEORY_AND_RATE_GRAPHS_SS2_SECOND_TERM_Q2
        val other = QuestionIds.all.first { it != q223 }
        conn.prepareStatement("INSERT INTO bookmark (questionId, topicId, addedAt) VALUES (?, ?, ?)")
            .apply {
                setString(1, q223)
                setString(2, "collision-theory-and-rate-graphs|ss2|second-term")
                setLong(3, 1_700_000_000_000L)
                executeUpdate()
            }
        conn.prepareStatement("INSERT INTO bookmark (questionId, topicId, addedAt) VALUES (?, ?, ?)")
            .apply {
                setString(1, other)
                setString(2, other.substringBeforeLast('#'))
                setLong(3, 1_700_000_100_000L)
                executeUpdate()
            }
        conn.prepareStatement(
            "INSERT INTO wrong_answer (questionId, topicId, chosenIndex, createdAt, epochDay) VALUES (?, ?, ?, ?, ?)"
        ).apply {
            setString(1, q223)
            setString(2, "collision-theory-and-rate-graphs|ss2|second-term")
            setInt(3, 1)
            setLong(4, 1_700_000_200_000L)
            setLong(5, 19_000L)
            executeUpdate()
        }
        conn.prepareStatement(
            "INSERT INTO wrong_answer (questionId, topicId, chosenIndex, createdAt, epochDay) VALUES (?, ?, ?, ?, ?)"
        ).apply {
            setString(1, other)
            setString(2, other.substringBeforeLast('#'))
            setInt(3, -1)
            setLong(4, 1_700_000_300_000L)
            setLong(5, 19_001L)
            executeUpdate()
        }
        conn.prepareStatement(
            "INSERT INTO quiz_attempt (topicId, correct, total, answeredAt, epochDay) VALUES (?, ?, ?, ?, ?)"
        ).apply {
            setString(1, "key:rate")
            setInt(2, 3)
            setInt(3, 4)
            setLong(4, 1_700_000_400_000L)
            setLong(5, 19_002L)
            executeUpdate()
        }
        conn.prepareStatement(
            "INSERT INTO exam_attempt (board, correct, total, durationSeconds, takenAt, epochDay) VALUES (?, ?, ?, ?, ?, ?)"
        ).apply {
            setString(1, "WAEC")
            setInt(2, 40)
            setInt(3, 50)
            setInt(4, 3000)
            setLong(5, 1_700_000_500_000L)
            setLong(6, 19_003L)
            executeUpdate()
        }
        conn.prepareStatement(
            "INSERT INTO lesson_progress (topicId, completed, lastViewedAt) VALUES (?, ?, ?)"
        ).apply {
            setString(1, "collision-theory-and-rate-graphs|ss2|second-term")
            setInt(2, 1)
            setLong(3, 1_700_000_600_000L)
            executeUpdate()
        }
    }

    /** Creates a populated v3 database file at [target] from the v3 fixture. */
    private fun createPopulatedV3File(target: File) {
        target.parentFile?.mkdirs()
        // Seed into a private temp file first, then copy into place. Seeding
        // directly at the Room path risks colliding with Robolectric's
        // SQLite runtime (stale -wal/-shm sidecars from a previous test
        // opening the same path), which surfaces as a JDBC SQLException on
        // connect. The temp file is fully closed (journal checkpointed)
        // before the copy, so only the main DB file is ever handed to Room.
        val seedFile = File.createTempFile("chemai-v3-seed", ".db")
        try {
            openSqlite(seedFile).use { conn ->
            val v3Text = javaClass.getResourceAsStream(
                "/schemas/com.chemai.learn.data.local.ChemAiDatabase/3.json"
            )!!.bufferedReader().readText()
            val createSqls = Regex("\"createSql\":\\s*\"((?:[^\"\\\\]|\\\\.)*)\"")
                .findAll(v3Text)
                .map { it.groupValues[1].replace("\\\"", "\"") }
                .toList()
            val tableNames = Regex("\"tableName\":\\s*\"([^\"]+)\"")
                .findAll(v3Text).map { it.groupValues[1] }.toList()
            assertEquals(8, createSqls.size)
            assertEquals(8, tableNames.size)
            conn.createStatement().use { st ->
                createSqls.zip(tableNames).forEach { (sql, table) ->
                    st.executeUpdate(sql.replace("\${TABLE_NAME}", table))
                }
            }
            // Room tracks the schema version in PRAGMA user_version.
            conn.createStatement().use { st ->
                st.executeUpdate("PRAGMA user_version = 3")
            }
            seedV3(conn)
            }
            deleteSidecars(target)
            seedFile.inputStream().use { input ->
                target.outputStream().use { output -> input.copyTo(output) }
            }
        } finally {
            seedFile.delete()
            deleteSidecars(seedFile)
        }
    }

    /** Deletes a SQLite database's WAL/SHM sidecar files, if present. */
    private fun deleteSidecars(db: File) {
        File("${db.absolutePath}-wal").delete()
        File("${db.absolutePath}-shm").delete()
        File("${db.absolutePath}-journal").delete()
    }

    /**
     * Opens a JDBC SQLite connection, retrying briefly on transient
     * "database is locked" style failures and rethrowing with the file path
     * in the message so any recurrence is diagnosable from CI logs alone.
     */
    private fun openSqlite(file: File): Connection {
        var last: Exception? = null
        repeat(5) { attempt ->
            try {
                return DriverManager.getConnection("jdbc:sqlite:${file.absolutePath}")
            } catch (e: Exception) {
                last = e
                if (attempt < 4) Thread.sleep(200L * (attempt + 1))
            }
        }
        throw java.sql.SQLException(
            "Could not open SQLite file ${file.absolutePath}: ${last?.message}", last
        )
    }

    @Test
    fun migrateV3ToV4PreservesAllStudentDataAndAssignsRevision1() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<android.content.Context>()
        // Unique DB name per test: the two tests must never share a path,
        // or the second Room open can collide with the first test's
        // still-flushing WAL sidecars under Robolectric.
        val dbFile = context.getDatabasePath(DB_PRESERVES)
        createPopulatedV3File(dbFile)

        val room = Room.databaseBuilder(context, ChemAiDatabase::class.java, DB_PRESERVES)
            .addMigrations(ChemAiDatabase.MIGRATION_3_4)
            .build()
        try {
            val dao = room.learningDao()

            // Bookmarks: preserved verbatim, revision 1 assigned.
            val bookmarks = dao.observeBookmarks().first()
            assertEquals(2, bookmarks.size)
            val q223Bookmark = bookmarks.single {
                it.questionId == QuestionIds.COLLISION_THEORY_AND_RATE_GRAPHS_SS2_SECOND_TERM_Q2
            }
            assertEquals("collision-theory-and-rate-graphs|ss2|second-term", q223Bookmark.topicId)
            assertEquals(1_700_000_000_000L, q223Bookmark.addedAt)
            assertEquals(1, q223Bookmark.questionRevision)
            assertTrue(bookmarks.all { it.questionRevision == 1 })

            // Wrong answers: ids, chosen indices, timestamps preserved.
            val wrong = dao.observeWrongAnswers().first()
            assertEquals(2, wrong.size)
            val q223Wrong = wrong.single {
                it.questionId == QuestionIds.COLLISION_THEORY_AND_RATE_GRAPHS_SS2_SECOND_TERM_Q2
            }
            assertEquals(1, q223Wrong.chosenIndex)
            assertEquals(1_700_000_200_000L, q223Wrong.createdAt)
            assertEquals(19_000L, q223Wrong.epochDay)
            assertEquals(1, q223Wrong.questionRevision)
            assertTrue(wrong.all { it.questionRevision == 1 })

            // Aggregate history untouched (no recalculation, no loss).
            val quizzes = dao.observeQuizAttempts().first()
            assertEquals(1, quizzes.size)
            assertEquals("key:rate", quizzes.single().topicId)
            assertEquals(3, quizzes.single().correct)
            assertEquals(4, quizzes.single().total)
            assertEquals(19_002L, quizzes.single().epochDay)

            val exams = dao.observeExamAttempts().first()
            assertEquals(1, exams.size)
            assertEquals("WAEC", exams.single().board)
            assertEquals(40, exams.single().correct)
            assertEquals(50, exams.single().total)
            assertEquals(19_003L, exams.single().epochDay)

            val progress = dao.observeAllProgress().first()
            assertEquals(1, progress.size)
            assertTrue(progress.single().completed)
            assertEquals(1_700_000_600_000L, progress.single().lastViewedAt)
        } finally {
            room.close()
            deleteSidecars(dbFile)
            dbFile.delete()
        }
    }

    @Test
    fun migratedDatabaseResolvesRevision1AndRejectsUnknownRevisions() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<android.content.Context>()
        val dbFile = context.getDatabasePath(DB_RESOLVES)
        createPopulatedV3File(dbFile)

        val room = Room.databaseBuilder(context, ChemAiDatabase::class.java, DB_RESOLVES)
            .addMigrations(ChemAiDatabase.MIGRATION_3_4)
            .build()
        try {
            val dao = room.learningDao()
            val q223Id = QuestionIds.COLLISION_THEORY_AND_RATE_GRAPHS_SS2_SECOND_TERM_Q2

            // Migrated rows resolve to exact revision-1 content.
            val bookmarks = dao.observeBookmarks().first()
            bookmarks.forEach { row ->
                val resolved = ExamQuestionBank.byIdAndRevision(row.questionId, row.questionRevision)
                assertNotNull("revision 1 must resolve for ${row.questionId}", resolved)
                assertEquals(1, resolved!!.revision)
            }
            val q223Wrong = dao.observeWrongAnswers().first()
                .single { it.questionId == q223Id }
            val q223 = ExamQuestionBank.byIdAndRevision(q223Wrong.questionId, q223Wrong.questionRevision)!!
            // Historical pick (index 1) resolves against revision-1 options.
            assertEquals("5 cm³/s", q223.options[q223Wrong.chosenIndex])
            assertEquals("1.67 cm³/s", q223.options[q223.correctIndex])

            // Unknown revisions/ids stay unresolved — never substituted.
            assertNull(ExamQuestionBank.byIdAndRevision(q223Id, 99))
            assertNull(ExamQuestionBank.byIdAndRevision("no-such-question", 1))
            assertEquals(listOf(1), ExamQuestionBank.revisions.revisionsOf(q223Id))

            // New records store the actual presented revision.
            val repo = LearningRepository(dao)
            assertTrue(repo.toggleBookmark("synthetic-q", "key:atom", questionRevision = 7))
            val stored = dao.bookmark("synthetic-q", 7)
            assertNotNull(stored)
            assertEquals(7, stored!!.questionRevision)
            assertNull(dao.bookmark("synthetic-q", 1))
        } finally {
            room.close()
            deleteSidecars(dbFile)
            dbFile.delete()
        }
    }

    private companion object {
        const val DB_PRESERVES = "migration-test-3-to-4-preserves"
        const val DB_RESOLVES = "migration-test-3-to-4-resolves"
    }
}
