package com.chemai.learn.chem.content.exam

import com.chemai.learn.chem.content.curriculum.CurriculumCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Regression guard for audit finding F-05: question [223] (the "volume–time
 * graph" rate item on the SS2 ⟨Second Term⟩ *Collision Theory and Rate Graphs*
 * topic) stored the wrong answer key.
 *
 * The stem describes a straight line from 0 cm³ at 10 s to 50 cm³ at 40 s, so
 * the rate is the gradient:
 *
 *     rate = (change in volume) ÷ (change in time)
 *          = (50 − 0) cm³ ÷ (40 − 10) s
 *          = 50 ÷ 30 ≈ 1.67 cm³/s
 *
 * The old key answered "1.25 cm³/s" (dividing by 40 instead of 30), a value the
 * stem's own explanation already contradicted. These tests pin the corrected
 * item, its self-consistent explanation, a single correct option, and the
 * unchanged identity that existing progress records depend on.
 */
class Question223CorrectionTest {

    /** The stable `ExamQuestion.id` of question [223]: `<topicId>#<index>`. */
    private val questionId = "collision-theory-and-rate-graphs|ss2|second-term#2"

    private val question = requireNotNull(ExamQuestionBank.byId(questionId)) {
        "question [223] must remain in the bank under its stable id"
    }

    /** The single value the corrected stem must yield. */
    private val correctValue = "%.2f cm³/s".format(50.0 / 30.0) // 50 ÷ 30 ≈ "1.67 cm³/s"

    @Test
    fun question223HasTheCorrectAnswer() {
        assertEquals(correctValue, "1.67 cm³/s")
        assertEquals(correctValue, question.options[question.correctIndex])
    }

    @Test
    fun question223ExplanationAgreesWithTheAnswer() {
        val explanation = question.explanation
        assertTrue("explanation must state the corrected value", explanation.contains("1.67"))
        assertTrue("explanation must show the 30 s interval", explanation.contains("30"))
        assertFalse("explanation must not retain the old 1.25 result", explanation.contains("1.25"))
        assertFalse("explanation must not divide by 40", explanation.contains("50 ÷ 40"))
    }

    @Test
    fun question223HasExactlyOneCorrectOption() {
        val matches = question.options.filter { it == correctValue }
        assertEquals("exactly one option equals the correct value", 1, matches.size)
        assertEquals(correctValue, matches.single())
        // No other option can be reached from the stem's arithmetic.
        assertTrue(question.options.filterIndexed { i, _ -> i != question.correctIndex }.all { it != correctValue })
    }

    @Test
    fun question223RemainsAccessibleUnderItsStableIdentity() {
        assertEquals(questionId, question.id)
        assertEquals("SS2", question.level)
        assertEquals("Second Term", question.term)
        assertEquals("rate", question.contentKey)
        // The embedded topic id must still resolve to a real syllabus topic.
        assertNotNull(CurriculumCatalog.topicById(question.topicId))
        assertEquals("Collision Theory and Rate Graphs", CurriculumCatalog.topicById(question.topicId)!!.title)
    }

    @Test
    fun unrelatedQuestionsRemainUnchanged() {
        // The whole bank is untouched: same size, ids unique, item is present once.
        assertEquals(439, ExamQuestionBank.size)
        assertEquals(1, ExamQuestionBank.all.count { it.id == questionId })

        // The two sibling items on the same topic are byte-for-byte unchanged.
        val siblingA = ExamQuestionBank.byId("collision-theory-and-rate-graphs|ss2|second-term#0")!!
        assertEquals(
            "On a concentration-time graph, the rate of reaction is given by the",
            siblingA.prompt
        )
        assertEquals(
            listOf("height of the curve", "gradient of the curve", "area under the curve", "colour of the curve"),
            siblingA.options
        )
        assertEquals(1, siblingA.correctIndex)

        val siblingB = ExamQuestionBank.byId("collision-theory-and-rate-graphs|ss2|second-term#1")!!
        assertEquals("A rate graph usually becomes less steep as time goes on because", siblingB.prompt)
        assertEquals(1, siblingB.correctIndex)
    }

    @Test
    fun existingProgressRecordsArePreserved() {
        // Progress records (bookmarks / wrong answers) reference the question by
        // its stable id, and record a chosen option index. The correction keeps
        // both the id and the option positions stable, so nothing is rewritten:
        //  - the correct option stays at index 0, so past "correct" flags are not
        //    inverted for attempts that selected index 0;
        //  - the distractor indices keep their original text, so past wrong
        //    answers still render the option the student actually chose.
        assertEquals(0, question.correctIndex)
        assertEquals("5 cm³/s", question.options[1])
        assertEquals("2 cm³/s", question.options[2])
        assertEquals("50 cm³/s", question.options[3])
        // No database migration is introduced: the schema (keyed by questionId)
        // is unchanged, and the id round-trips through the bank.
        assertEquals(question, ExamQuestionBank.byId(questionId))
    }
}
