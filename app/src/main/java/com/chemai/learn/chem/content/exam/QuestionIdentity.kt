package com.chemai.learn.chem.content.exam

/**
 * Revision-aware identity for examination questions (Stage 6.2-D.3A).
 *
 * A question id ([QuestionIds]) is permanent: it names one question forever,
 * independently of where that question is declared in the source. The content
 * behind an id may still need to change over time (a corrected explanation, a
 * reworded stem), so each id carries numbered revisions. Revision 1 is the
 * content frozen from the pre-D.3A bank at commit
 * 3804e08e31feff701f3d3f5d204ad5254e0838d5; a future edit to a question must be
 * published as revision 2 (or higher), never by rewriting revision 1.
 *
 * Lookup contract:
 *  - [QuestionRevisionRegistry.byId] resolves an id to its current (highest)
 *    revision — this is the revision-aware equivalent of the legacy id-only
 *    lookup, and it is what new code should prefer.
 *  - [QuestionRevisionRegistry.byIdAndRevision] resolves an exact
 *    (id, revision) pair, or returns null when that revision does not exist.
 *  - [ExamQuestionBank.byId] keeps the original id-only signature and
 *    behaviour for existing callers (bookmarks, wrong-answer records, the
 *    revision screen). It returns the current revision of the id, which for
 *    every existing question is revision 1, so stored records keep resolving
 *    to exactly the content they were recorded against.
 *
 * An existing revision can never be silently overwritten: registration fails
 * loudly when the (id, revision) pair is already taken.
 */

/** Thrown when code attempts to register a revision that already exists. */
class DuplicateQuestionRevisionException(id: String, revision: Int) :
    IllegalStateException("Question revision already registered: id=$id revision=$revision")

/**
 * Immutable registry mapping (question id, revision) to the exact question
 * content of that revision: stem, ordered options, correct index, explanation
 * and metadata ([ExamQuestion] carries all of it).
 *
 * Registration is append-only. Publishing changed content requires a new
 * revision number; attempting to register an existing (id, revision) pair —
 * even with identical content — throws [DuplicateQuestionRevisionException]
 * instead of silently replacing the frozen revision.
 */
class QuestionRevisionRegistry internal constructor(
    initial: Map<Pair<String, Int>, ExamQuestion>
) {
    private val revisions: MutableMap<Pair<String, Int>, ExamQuestion> = initial.toMutableMap()

    /** The registered revisions for [id], ascending; empty for an unknown id. */
    fun revisionsOf(id: String): List<Int> =
        revisions.keys.filter { it.first == id }.map { it.second }.sorted()

    /** True when an exact (id, revision) pair has been registered. */
    fun contains(id: String, revision: Int): Boolean = revisions.containsKey(id to revision)

    /**
     * Registers [question] under its own (id, revision). Throws
     * [DuplicateQuestionRevisionException] when that pair already exists, so an
     * existing revision can never be silently overwritten.
     */
    fun register(question: ExamQuestion) {
        val key = question.id to question.revision
        check(key !in revisions) { "Question revision already registered: id=${question.id} revision=${question.revision}" }
        revisions[key] = question
    }

    /** Exact (id, revision) lookup; null for unknown ids or revisions. */
    fun byIdAndRevision(id: String, revision: Int): ExamQuestion? = revisions[id to revision]

    /**
     * Current-revision lookup: the highest registered revision for [id], or
     * null for an unknown id. For every existing question this is revision 1.
     */
    fun byId(id: String): ExamQuestion? =
        revisions.entries
            .filter { it.key.first == id }
            .maxByOrNull { it.key.second }
            ?.value
}

/**
 * Builds the registry holding the frozen revision 1 of every known question.
 * Stage 6.2-D.3C revision-2 replacements are registered on top of the
 * returned registry by [ExamQuestionBank]; this builder stays rev-1-only so
 * tests can construct isolated rev-1 registries.
 */
internal fun buildQuestionRevisionRegistry(questions: List<ExamQuestion>): QuestionRevisionRegistry {
    val byPair = LinkedHashMap<Pair<String, Int>, ExamQuestion>()
    questions.forEach { question ->
        val key = question.id to question.revision
        // Fail fast at class-initialisation time: a duplicated (id, revision)
        // pair in the bank is a programming error, never a silent overwrite.
        check(key !in byPair) { "Duplicate question revision in bank: id=${question.id} revision=${question.revision}" }
        byPair[key] = question
    }
    return QuestionRevisionRegistry(byPair)
}
