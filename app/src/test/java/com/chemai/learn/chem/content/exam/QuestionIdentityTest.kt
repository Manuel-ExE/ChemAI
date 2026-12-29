package com.chemai.learn.chem.content.exam

import com.chemai.learn.chem.content.curriculum.CurriculumCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test

/**
 * Stage 6.2-D.3A guards: permanent explicit question identities and
 * revision-aware lookup.
 *
 * The expected content is NOT derived from the implementation under test. It
 * comes from `question-bank-baseline-3804e08.tsv`, captured from the original
 * position-derived implementation at commit
 * 3804e08e31feff701f3d3f5d204ad5254e0838d5 (columns: position, id, topicId,
 * level, term, topicTitle, contentKey, prompt, correctIndex, options joined
 * with U+001F, explanation; text fields escape `\`, tab and newlines).
 * Re-capturing or regenerating that file from the current code would defeat
 * its purpose: it is the frozen record of what every id meant before D.3A.
 */
class QuestionIdentityTest {

    private data class BaselineRow(
        val id: String,
        val topicId: String,
        val level: String,
        val term: String,
        val topicTitle: String,
        val contentKey: String,
        val prompt: String,
        val correctIndex: Int,
        val options: List<String>,
        val explanation: String
    )

    private fun unescape(s: String): String = buildString {
        var i = 0
        while (i < s.length) {
            if (s[i] == '\\' && i + 1 < s.length) {
                when (s[i + 1]) {
                    'n' -> append('\n')
                    'r' -> append('\r')
                    't' -> append('\t')
                    '\\' -> append('\\')
                    else -> {
                        append(s[i])
                        append(s[i + 1])
                    }
                }
                i += 2
            } else {
                append(s[i])
                i++
            }
        }
    }

    private fun loadBaseline(): List<BaselineRow> {
        val stream = javaClass.getResourceAsStream("/exam/question-bank-baseline-3804e08.tsv")
        assertNotNull("frozen baseline resource must be present", stream)
        return stream!!.bufferedReader().readLines().filter { it.isNotEmpty() }.map { line ->
            val f = line.split('\t')
            assertEquals("baseline row must have 11 fields", 11, f.size)
            BaselineRow(
                id = unescape(f[1]),
                topicId = unescape(f[2]),
                level = unescape(f[3]),
                term = unescape(f[4]),
                topicTitle = unescape(f[5]),
                contentKey = unescape(f[6]),
                prompt = unescape(f[7]),
                correctIndex = f[8].toInt(),
                options = f[9].split('\u001F').map { unescape(it) },
                explanation = unescape(f[10])
            )
        }
    }

    private val baseline: List<BaselineRow> by lazy { loadBaseline() }

    @Test
    fun baselineFixtureItselfCoversAll439Questions() {
        assertEquals(439, baseline.size)
        assertEquals(439, baseline.map { it.id }.toSet().size)
    }

    @Test
    fun all439IdsAndOriginalContentAreUnchanged() {
        assertEquals(439, ExamQuestionBank.size)
        val byId = ExamQuestionBank.all.associateBy { it.id }
        assertEquals(439, byId.size)
        baseline.forEach { row ->
            val q = byId[row.id]
            assertNotNull("missing question id=${row.id}", q)
            assertEquals(row.topicId, q!!.topicId)
            assertEquals(row.level, q.level)
            assertEquals(row.term, q.term)
            assertEquals(row.topicTitle, q.topicTitle)
            assertEquals(row.contentKey, q.contentKey)
            assertEquals("prompt of ${row.id}", row.prompt, q.prompt)
            assertEquals("options of ${row.id}", row.options, q.options)
            assertEquals("correctIndex of ${row.id}", row.correctIndex, q.correctIndex)
            assertEquals("explanation of ${row.id}", row.explanation, q.explanation)
        }
        // And nothing extra: the bank holds exactly the frozen ids.
        assertEquals(baseline.map { it.id }.toSet(), ExamQuestionBank.all.map { it.id }.toSet())
    }

    @Test
    fun idsAreExplicitUniqueAndIndependentOfDeclarationOrder() {
        // The explicit registry is the source of truth, verbatim.
        assertEquals(439, QuestionIds.all.size)
        assertEquals(439, QuestionIds.all.toSet().size)
        assertEquals(baseline.map { it.id }.toSet(), QuestionIds.all.toSet())
        // Every bank question carries its registered literal id...
        ExamQuestionBank.all.forEach { q ->
            assertTrue("bank id must be a registered literal: ${q.id}", q.id in QuestionIds.all.toSet())
        }
        // ...and identity does not depend on position: reversing the bank's
        // declaration order cannot change which content an id resolves to.
        val reversed = ExamQuestionBank.all.reversed()
        val originalById = ExamQuestionBank.all.associateBy { it.id }
        reversed.forEach { q -> assertEquals(originalById[q.id], q) }
        // The Q223 regression id is present as an explicit constant.
        assertEquals(
            "collision-theory-and-rate-graphs|ss2|second-term#2",
            QuestionIds.COLLISION_THEORY_AND_RATE_GRAPHS_SS2_SECOND_TERM_Q2
        )
    }

    @Test
    fun everyLegacyIdResolvesAtRevision1WithExactContent() {
        baseline.forEach { row ->
            // Stage 6.2-D.3C: 32 ids now also carry a revision 2, so the
            // legacy id-only lookup returns the CURRENT revision for those
            // and revision 1 for the rest. Exact revision-1 content must
            // still resolve verbatim for every id.
            val revised = ExamQuestionBank.byIdAndRevision(row.id, 1)
            assertNotNull("revision 1 lookup failed for ${row.id}", revised)
            assertEquals(1, revised!!.revision)
            assertEquals(row.prompt, revised.prompt)
            assertEquals(row.options, revised.options)
            assertEquals(row.correctIndex, revised.correctIndex)
            assertEquals(row.explanation, revised.explanation)
            val legacy = ExamQuestionBank.byId(row.id)
            assertNotNull("legacy lookup failed for ${row.id}", legacy)
            if (row.id in QuestionRevisionsD3CTest.REPLACED_IDS) {
                assertEquals(listOf(1, 2), ExamQuestionBank.revisions.revisionsOf(row.id))
                assertEquals(2, legacy!!.revision)
            } else {
                assertEquals(legacy, revised)
                assertEquals(listOf(1), ExamQuestionBank.revisions.revisionsOf(row.id))
            }
        }
    }

    @Test
    fun unknownIdsAndRevisionsAreHandledSafely() {
        assertNull(ExamQuestionBank.byId("not-a-real-id"))
        assertNull(ExamQuestionBank.byId(""))
        assertNull(ExamQuestionBank.byIdAndRevision("not-a-real-id", 1))
        val known = baseline.first().id
        // `known` (introduction-to-chemistry|ss1|first-term#0) was NOT
        // replaced in D.3C, so it has no revision 2; revision 3 must not
        // exist for any id either.
        assertNull(ExamQuestionBank.byIdAndRevision(known, 2))
        // A replaced id does carry revision 2 — but never revision 3.
        val replaced = "chemical-industries|ss1|first-term#0"
        assertEquals(2, ExamQuestionBank.byIdAndRevision(replaced, 2)!!.revision)
        assertNull(ExamQuestionBank.byIdAndRevision(known, 3))
        assertNull(ExamQuestionBank.byIdAndRevision(replaced, 3))
        assertNull(ExamQuestionBank.byIdAndRevision(known, 0))
        assertNull(ExamQuestionBank.byIdAndRevision(known, -1))
        assertTrue(ExamQuestionBank.revisions.revisionsOf("not-a-real-id").isEmpty())
    }

    @Test
    fun existingRevisionCannotBeSilentlyOverwritten() {
        val knownId = baseline.first().id
        // Exercise an isolated registry built from the same bank contents, so
        // the successful rev-2 registration below cannot leak into other tests
        // that observe the shared ExamQuestionBank.revisions.
        val registry = buildQuestionRevisionRegistry(ExamQuestionBank.all)

        // Re-registering revision 1 — even with identical content — must fail.
        val original = ExamQuestionBank.byIdAndRevision(knownId, 1)!!
        try {
            registry.register(original.copy(prompt = "tampered stem"))
            fail("registering an existing (id, revision) must throw")
        } catch (expected: IllegalStateException) {
            assertTrue(expected.message!!.contains(knownId))
        }
        try {
            registry.register(original)
            fail("re-registering the identical revision must throw")
        } catch (expected: IllegalStateException) {
            // expected
        }
        // The frozen revision is untouched by the failed attempts.
        assertEquals(original, registry.byIdAndRevision(knownId, 1))
        assertEquals(listOf(1), registry.revisionsOf(knownId))

        // A genuinely new revision number is accepted and becomes current,
        // while revision 1 remains available verbatim.
        val rev2 = original.copy(revision = 2, explanation = "revised explanation")
        registry.register(rev2)
        assertEquals(listOf(1, 2), registry.revisionsOf(knownId))
        assertEquals(original, registry.byIdAndRevision(knownId, 1))
        assertEquals(rev2, registry.byIdAndRevision(knownId, 2))
        assertEquals(rev2, registry.byId(knownId))
    }

    @Test
    fun boardTopicSelectionAndQuestion223RegressionStillPass() {
        // Bank shape: 120 topics, 439 questions, board/topic selection intact.
        assertEquals(120, CurriculumCatalog.topics.size)
        assertEquals(439, ExamQuestionBank.size)
        com.chemai.learn.domain.exam.ExamBoard.entries.forEach { board ->
            val pool = ExamQuestionBank.forBoard(board)
            assertTrue(pool.all { it.level in board.levels })
            assertEquals(
                minOf(board.objectiveCount, pool.size),
                ExamQuestionBank.paper(board).size
            )
        }
        // Question 223 (6.2-C correction) intact under its stable identity.
        val q223 = ExamQuestionBank.byIdAndRevision(
            QuestionIds.COLLISION_THEORY_AND_RATE_GRAPHS_SS2_SECOND_TERM_Q2, 1
        )
        assertNotNull(q223)
        assertEquals("1.67 cm³/s", q223!!.options[q223.correctIndex])
        assertEquals(0, q223.correctIndex)
        assertTrue(q223.explanation.contains("1.67"))
    }
}
