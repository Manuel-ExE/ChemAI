package com.chemai.learn.chem.content.exam

import com.chemai.learn.chem.content.curriculum.CurriculumCatalog
import com.chemai.learn.domain.exam.ExamBoard
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Guards the structured examination question bank: it is built from every
 * topic-specific lesson's practice questions, ids are stable and unique, and a
 * board paper respects the board's level scope and objective count.
 */
class ExamQuestionBankTest {

    @Test
    fun bankIsBuiltFromEveryTopicPracticeQuestion() {
        val expected = CurriculumCatalog.topics.sumOf { CurriculumCatalog.practiceFor(it).size }
        assertEquals(expected, ExamQuestionBank.size)
        assertTrue("the bank must be substantial", ExamQuestionBank.size >= 120)
    }

    @Test
    fun everyQuestionIsWellFormedWithAStableUniqueId() {
        val ids = ExamQuestionBank.all.map { it.id }
        assertEquals("ids must be unique", ids.size, ids.toSet().size)
        ExamQuestionBank.all.forEach { question ->
            assertTrue("id must embed its topic id", question.id.startsWith("${question.topicId}#"))
            assertTrue("prompt", question.prompt.isNotBlank())
            assertTrue("options", question.options.size >= 2)
            assertTrue("correct index", question.correctIndex in question.options.indices)
            assertTrue("explanation", question.explanation.isNotBlank())
            assertTrue("level", question.level.isNotBlank())
        }
    }

    @Test
    fun byIdRoundTripsEveryQuestion() {
        // Stage 6.2-D.3C: `all` is the frozen revision-1 bank; id-only
        // lookup returns the CURRENT revision, so round-trip against
        // `current` (which equals `all` for unreplaced ids).
        ExamQuestionBank.current.forEach { question ->
            assertEquals(question, ExamQuestionBank.byId(question.id))
        }
        assertTrue(ExamQuestionBank.byId("not-a-real-id") == null)
    }

    @Test
    fun forLevelAndForBoardFilterByScope() {
        assertTrue(ExamQuestionBank.forLevel("SS1").all { it.level == "SS1" })
        ExamBoard.entries.forEach { board ->
            val pool = ExamQuestionBank.forBoard(board)
            assertTrue("${board.label} pool must be non-empty", pool.isNotEmpty())
            assertTrue(pool.all { it.level in board.levels })
        }
    }

    @Test
    fun paperMatchesTheBoardObjectiveCountAndScope() {
        ExamBoard.entries.forEach { board ->
            val pool = ExamQuestionBank.forBoard(board)
            val paper = ExamQuestionBank.paper(board)
            assertEquals(minOf(board.objectiveCount, pool.size), paper.size)
            assertTrue(paper.all { it.level in board.levels })
        }
    }

    @Test
    fun paperIsDeterministicForAGivenSeed() {
        val a = ExamQuestionBank.paper(ExamBoard.WAEC, seed = 42L).map { it.id }
        val b = ExamQuestionBank.paper(ExamBoard.WAEC, seed = 42L).map { it.id }
        assertEquals(a, b)
    }

    @Test
    fun jambPaperDrawsOnlyFromSS3() {
        val paper = ExamQuestionBank.paper(ExamBoard.JAMB)
        assertNotNull(paper)
        assertTrue(paper.isNotEmpty())
        assertTrue(paper.all { it.level == "SS3" })
    }
}
