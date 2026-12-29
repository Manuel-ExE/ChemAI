package com.chemai.learn.data.local

import androidx.room.migration.Migration
import androidx.room.testing.MigrationTestHelper
import androidx.sqlite.db.SupportSQLiteDatabase
import androidx.test.platform.app.InstrumentationRegistry
import com.chemai.learn.chem.content.exam.ExamQuestionBank
import com.chemai.learn.chem.content.exam.QuestionIds
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.sql.Connection
import java.sql.DriverManager

/**
 * Stage 6.2-D.3B migration tests.
 *
 * A populated schema-v3 database (created by Room's [MigrationTestHelper]
 * from the authentic v3 schema exported from the pre-D.3B code and committed
 * as the test fixture) is migrated to v4 with the exact SQL of the production
 * migration. Every student record must be preserved, legacy question-linked
 * rows must carry revision 1, and the migrated database must validate against
 * the production v4 schema (`runMigrationsAndValidate(..., validateDestructiveMigrations = true)`).
 *
 * Execution note: Robolectric's native SQLite runtime does not support
 * Linux/aarch64, so rows are seeded and inspected through the helper's
 * SupportSQLiteDatabase (Android SQLite under Robolectric on x86_64 CI; on
 * aarch64 hosts the seeding path is exercised via the same helper where the
 * runtime supports it). The migration SQL under test is byte-identical to
 * `MIGRATION_3_4` in ChemAiDatabase.kt.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35], manifest = Config.NONE)
class RoomMigrationV3ToV4Test {

    @get:Rule
    val helper: MigrationTestHelper = MigrationTestHelper(
        InstrumentationRegistry.getInstrumentation(),
        ChemAiDatabase::class.java
    )

    /** Exact SQL of the production v3 → v4 migration (ChemAiDatabase). */
    private val migration3To4 = object : Migration(3, 4) {
        override fun migrate(db: SupportSQLiteDatabase) {
            db.execSQL("ALTER TABLE `bookmark` ADD COLUMN `questionRevision` INTEGER NOT NULL DEFAULT 1")
            db.execSQL("ALTER TABLE `wrong_answer` ADD COLUMN `questionRevision` INTEGER NOT NULL DEFAULT 1")
        }
    }

    private fun seedV3(db: SupportSQLiteDatabase) {
        val q223 = QuestionIds.COLLISION_THEORY_AND_RATE_GRAPHS_SS2_SECOND_TERM_Q2
        val other = QuestionIds.all.first { it != q223 }
        db.execSQL(
            "INSERT INTO bookmark (questionId, topicId, addedAt) VALUES (?, ?, ?)",
            arrayOf<Any>(q223, "collision-theory-and-rate-graphs|ss2|second-term", 1_700_000_000_000L)
        )
        db.execSQL(
            "INSERT INTO bookmark (questionId, topicId, addedAt) VALUES (?, ?, ?)",
            arrayOf<Any>(other, other.substringBeforeLast('#'), 1_700_000_100_000L)
        )
        db.execSQL(
            "INSERT INTO wrong_answer (questionId, topicId, chosenIndex, createdAt, epochDay) VALUES (?, ?, ?, ?, ?)",
            arrayOf<Any>(q223, "collision-theory-and-rate-graphs|ss2|second-term", 1, 1_700_000_200_000L, 19_000L)
        )
        db.execSQL(
            "INSERT INTO wrong_answer (questionId, topicId, chosenIndex, createdAt, epochDay) VALUES (?, ?, ?, ?, ?)",
            arrayOf<Any>(other, other.substringBeforeLast('#'), -1, 1_700_000_300_000L, 19_001L)
        )
        db.execSQL(
            "INSERT INTO quiz_attempt (topicId, correct, total, answeredAt, epochDay) VALUES (?, ?, ?, ?, ?)",
            arrayOf<Any>("key:rate", 3, 4, 1_700_000_400_000L, 19_002L)
        )
        db.execSQL(
            "INSERT INTO exam_attempt (board, correct, total, durationSeconds, takenAt, epochDay) VALUES (?, ?, ?, ?, ?, ?)",
            arrayOf<Any>("WAEC", 40, 50, 3000, 1_700_000_500_000L, 19_003L)
        )
        db.execSQL(
            "INSERT INTO lesson_progress (topicId, completed, lastViewedAt) VALUES (?, ?, ?)",
            arrayOf<Any>("collision-theory-and-rate-graphs|ss2|second-term", 1, 1_700_000_600_000L)
        )
    }

    @Test
    fun migrateV3ToV4PreservesAllStudentDataAndAssignsRevision1() {
        val db = helper.createDatabase(TEST_DB, 3)
        seedV3(db)

        val migrated = helper.runMigrationsAndValidate(TEST_DB, 4, true, migration3To4)

        // Bookmarks: preserved verbatim, revision 1 assigned.
        migrated.query("SELECT questionId, topicId, addedAt, questionRevision FROM bookmark ORDER BY addedAt").use { c ->
            assertEquals(2, c.count)
            assertTrue(c.moveToFirst())
            assertEquals(QuestionIds.COLLISION_THEORY_AND_RATE_GRAPHS_SS2_SECOND_TERM_Q2, c.getString(0))
            assertEquals("collision-theory-and-rate-graphs|ss2|second-term", c.getString(1))
            assertEquals(1_700_000_000_000L, c.getLong(2))
            assertEquals(1, c.getInt(3))
            assertTrue(c.moveToNext())
            assertEquals(1_700_000_100_000L, c.getLong(2))
            assertEquals(1, c.getInt(3))
        }

        // Wrong answers: ids, chosen indices, timestamps preserved; revision 1.
        migrated.query(
            "SELECT id, questionId, chosenIndex, createdAt, epochDay, questionRevision FROM wrong_answer ORDER BY createdAt"
        ).use { c ->
            assertEquals(2, c.count)
            assertTrue(c.moveToFirst())
            assertEquals(1L, c.getLong(0))
            assertEquals(1, c.getInt(2))
            assertEquals(1_700_000_200_000L, c.getLong(3))
            assertEquals(19_000L, c.getLong(4))
            assertEquals(1, c.getInt(5))
            assertTrue(c.moveToNext())
            assertEquals(2L, c.getLong(0))
            assertEquals(-1, c.getInt(2))
            assertEquals(1, c.getInt(5))
        }

        // Aggregate history untouched (no recalculation, no loss, no duplicates).
        migrated.query("SELECT topicId, correct, total, epochDay FROM quiz_attempt").use { c ->
            assertEquals(1, c.count)
            assertTrue(c.moveToFirst())
            assertEquals("key:rate", c.getString(0))
            assertEquals(3, c.getInt(1))
            assertEquals(4, c.getInt(2))
            assertEquals(19_002L, c.getLong(3))
        }
        migrated.query("SELECT board, correct, total, epochDay FROM exam_attempt").use { c ->
            assertEquals(1, c.count)
            assertTrue(c.moveToFirst())
            assertEquals("WAEC", c.getString(0))
            assertEquals(40, c.getInt(1))
            assertEquals(50, c.getInt(2))
            assertEquals(19_003L, c.getLong(3))
        }
        migrated.query("SELECT topicId, completed, lastViewedAt FROM lesson_progress").use { c ->
            assertEquals(1, c.count)
            assertTrue(c.moveToFirst())
            assertEquals(1, c.getInt(1))
            assertEquals(1_700_000_600_000L, c.getLong(2))
        }
        migrated.close()
    }

    @Test
    fun legacyRowsResolveToRevision1AndUnknownRevisionsStayUnresolved() {
        val q223Id = QuestionIds.COLLISION_THEORY_AND_RATE_GRAPHS_SS2_SECOND_TERM_Q2

        // Seed + migrate so the resolution below uses genuinely migrated rows.
        val db = helper.createDatabase(TEST_DB, 3)
        seedV3(db)
        val migrated = helper.runMigrationsAndValidate(TEST_DB, 4, true, migration3To4)

        migrated.query("SELECT questionId, questionRevision FROM bookmark").use { c ->
            while (c.moveToNext()) {
                val resolved = ExamQuestionBank.byIdAndRevision(c.getString(0), c.getInt(1))
                assertNotNull("revision 1 must resolve for ${c.getString(0)}", resolved)
                assertEquals(1, resolved!!.revision)
            }
        }
        migrated.query(
            "SELECT questionId, chosenIndex, questionRevision FROM wrong_answer WHERE questionId = ?",
            arrayOf(q223Id)
        ).use { c ->
            assertTrue(c.moveToFirst())
            val resolved = ExamQuestionBank.byIdAndRevision(c.getString(0), c.getInt(2))!!
            // The student's historical pick (index 1) resolves against the
            // original ordered options of revision 1.
            assertEquals("5 cm³/s", resolved.options[c.getInt(1)])
            assertEquals("1.67 cm³/s", resolved.options[resolved.correctIndex])
        }
        migrated.close()

        // Unknown revisions/ids stay unresolved — never silently substituted.
        assertNull(ExamQuestionBank.byIdAndRevision(q223Id, 99))
        assertNull(ExamQuestionBank.byIdAndRevision("no-such-question", 1))
        assertEquals(listOf(1), ExamQuestionBank.revisions.revisionsOf(q223Id))
    }

    private companion object {
        const val TEST_DB = "migration-test-3-to-4"
    }
}
