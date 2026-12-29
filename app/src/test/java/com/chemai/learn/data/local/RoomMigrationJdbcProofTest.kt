package com.chemai.learn.data.local

import com.chemai.learn.chem.content.exam.ExamQuestionBank
import com.chemai.learn.chem.content.exam.QuestionIds
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import java.sql.Connection
import java.sql.DriverManager

/**
 * Stage 6.2-D.3B migration proof on real SQLite (JDBC), runnable on any host
 * architecture — including Linux/aarch64, where Robolectric's native SQLite
 * runtime is unsupported.
 *
 * Builds the authentic v3 schema from the committed fixture (exported from
 * the pre-D.3B code), seeds a populated student database, applies the exact
 * production migration SQL, and verifies every row survives with revision 1
 * assigned to legacy question-linked records. The Room-open/schema-validation
 * step is covered by [RoomMigrationV3ToV4Test] on x86_64 CI.
 */
class RoomMigrationJdbcProofTest {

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

    /** Exact SQL of the production v3 → v4 migration (ChemAiDatabase). */
    private fun migrate3To4(conn: Connection) {
        conn.createStatement().use { st ->
            st.executeUpdate("ALTER TABLE `bookmark` ADD COLUMN `questionRevision` INTEGER NOT NULL DEFAULT 1")
            st.executeUpdate("ALTER TABLE `wrong_answer` ADD COLUMN `questionRevision` INTEGER NOT NULL DEFAULT 1")
        }
    }

    @Test
    fun migrateV3ToV4PreservesAllStudentDataAndAssignsRevision1() {
        val file: File = File.createTempFile("chemai-v3-to-v4", ".db")
        file.delete()
        try {
            DriverManager.getConnection("jdbc:sqlite:${file.absolutePath}").use { conn ->
                val v3Text = javaClass.getResourceAsStream(
                    "/schemas/com.chemai.learn.data.local.ChemAiDatabase/3.json"
                )!!.bufferedReader().readText()
                val createSqls = Regex("\"createSql\":\\s*\"((?:[^\"\\\\]|\\\\.)*)\"")
                    .findAll(v3Text)
                    .map { it.groupValues[1].replace("\\\"", "\"") }
                    .toList()
                assertEquals("v3 fixture must define all 8 tables", 8, createSqls.size)
                conn.createStatement().use { st ->
                    // Room's exported createSql uses a `${TABLE_NAME}` placeholder.
                    val tableNames = Regex("\"tableName\":\\s*\"([^\"]+)\"")
                        .findAll(v3Text).map { it.groupValues[1] }.toList()
                    assertEquals(8, tableNames.size)
                    createSqls.zip(tableNames).forEach { (sql, table) ->
                        st.executeUpdate(sql.replace("\${TABLE_NAME}", table))
                    }
                }
                seedV3(conn)

                migrate3To4(conn)

                conn.createStatement().use { st ->
                    st.executeQuery(
                        "SELECT questionId, topicId, addedAt, questionRevision FROM bookmark ORDER BY addedAt"
                    ).use { rs ->
                        assertTrue(rs.next())
                        assertEquals(
                            QuestionIds.COLLISION_THEORY_AND_RATE_GRAPHS_SS2_SECOND_TERM_Q2,
                            rs.getString(1)
                        )
                        assertEquals("collision-theory-and-rate-graphs|ss2|second-term", rs.getString(2))
                        assertEquals(1_700_000_000_000L, rs.getLong(3))
                        assertEquals(1, rs.getInt(4))
                        assertTrue(rs.next())
                        assertEquals(1_700_000_100_000L, rs.getLong(3))
                        assertEquals(1, rs.getInt(4))
                        assertTrue(!rs.next())
                    }
                    st.executeQuery(
                        "SELECT id, questionId, chosenIndex, createdAt, epochDay, questionRevision " +
                            "FROM wrong_answer ORDER BY createdAt"
                    ).use { rs ->
                        assertTrue(rs.next())
                        assertEquals(1L, rs.getLong(1))
                        assertEquals(1, rs.getInt(3))
                        assertEquals(1_700_000_200_000L, rs.getLong(4))
                        assertEquals(19_000L, rs.getLong(5))
                        assertEquals(1, rs.getInt(6))
                        assertTrue(rs.next())
                        assertEquals(2L, rs.getLong(1))
                        assertEquals(-1, rs.getInt(3))
                        assertEquals(1, rs.getInt(6))
                        assertTrue(!rs.next())
                    }
                    st.executeQuery("SELECT topicId, correct, total, epochDay FROM quiz_attempt").use { rs ->
                        assertTrue(rs.next())
                        assertEquals("key:rate", rs.getString(1))
                        assertEquals(3, rs.getInt(2))
                        assertEquals(4, rs.getInt(3))
                        assertEquals(19_002L, rs.getLong(4))
                        assertTrue(!rs.next())
                    }
                    st.executeQuery("SELECT board, correct, total, epochDay FROM exam_attempt").use { rs ->
                        assertTrue(rs.next())
                        assertEquals("WAEC", rs.getString(1))
                        assertEquals(40, rs.getInt(2))
                        assertEquals(50, rs.getInt(3))
                        assertEquals(19_003L, rs.getLong(4))
                        assertTrue(!rs.next())
                    }
                    st.executeQuery("SELECT topicId, completed, lastViewedAt FROM lesson_progress").use { rs ->
                        assertTrue(rs.next())
                        assertEquals(1, rs.getInt(2))
                        assertEquals(1_700_000_600_000L, rs.getLong(3))
                        assertTrue(!rs.next())
                    }
                }
            }
        } finally {
            file.delete()
        }
    }

    @Test
    fun legacyRowsResolveToRevision1AndUnknownRevisionsStayUnresolved() {
        val q223Id = QuestionIds.COLLISION_THEORY_AND_RATE_GRAPHS_SS2_SECOND_TERM_Q2
        val resolved = ExamQuestionBank.byIdAndRevision(q223Id, 1)
        assertNotNull(resolved)
        assertEquals(1, resolved!!.revision)
        // Historical pick index 1 resolves against revision 1's ordered options.
        assertEquals("5 cm³/s", resolved.options[1])
        assertEquals("1.67 cm³/s", resolved.options[resolved.correctIndex])
        assertEquals(resolved, ExamQuestionBank.byId(q223Id))

        assertNull(ExamQuestionBank.byIdAndRevision(q223Id, 99))
        assertNull(ExamQuestionBank.byIdAndRevision("no-such-question", 1))
        assertEquals(listOf(1), ExamQuestionBank.revisions.revisionsOf(q223Id))
    }
}
