package com.chemai.learn.chem.content.exam

import com.chemai.learn.chem.content.curriculum.ChemTopic
import com.chemai.learn.chem.content.curriculum.CurriculumCatalog
import com.chemai.learn.domain.exam.ExamBoard
import kotlin.random.Random

/**
 * One objective (multiple-choice) examination question together with the topic
 * it came from. The [id] is permanent and explicit (see [QuestionIds]): it is
 * the verbatim legacy id (`"<topicId>#<index>"`) frozen as a literal, so it no
 * longer depends on declaration order. Bookmarks, wrong answers and analytics
 * refer back to the exact question offline through this id.
 *
 * [revision] numbers the content revisions behind the id (Stage 6.2-D.3A):
 * revision 1 is the content frozen from the pre-D.3A bank. A future content
 * change to an existing id must be published as a new revision, never by
 * editing an existing revision in place — see [QuestionRevisionRegistry].
 */
data class ExamQuestion(
    val id: String,
    val topicId: String,
    val level: String,
    val term: String,
    val topicTitle: String,
    val contentKey: String,
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val revision: Int = 1
)

/**
 * The structured examination question bank, built directly from the 120
 * topic-specific lessons (each contributes its practice questions, with their
 * answer explanations). It is entirely offline static data, so it works with
 * no network connection. Papers are drawn per board from the appropriate
 * class levels.
 *
 * Identity model (Stage 6.2-D.3A): every question's id is the explicit literal
 * registered in [QuestionIds] for its (topic, practice position at freeze
 * time) pair. Declaration order no longer affects identity — reordering
 * practice items in a lesson cannot reassign an id to different content. The
 * practice item at a given position is matched to its frozen id at build
 * time, and the build fails loudly if the bank's shape ever diverges from the
 * frozen registry (missing id, unregistered id, or a topic whose practice
 * list has grown/shrunk), instead of silently minting position-derived ids.
 */
object ExamQuestionBank {

    /**
     * Frozen id for each (topic id, practice position at freeze time) pair.
     * Derived once from [QuestionIds] — the explicit registry is the source of
     * truth; this index only adapts it to the lesson-declaration build below.
     */
    private val frozenIdByTopicAndPosition: Map<Pair<String, Int>, String> = buildMap {
        QuestionIds.all.forEach { id ->
            val position = id.substringAfterLast('#').toInt()
            put(id.substringBeforeLast('#') to position, id)
        }
    }

    val all: List<ExamQuestion> = buildList {
        CurriculumCatalog.topics.forEach { topic: ChemTopic ->
            CurriculumCatalog.practiceFor(topic).forEachIndexed { index, question ->
                val id = frozenIdByTopicAndPosition[topic.id to index]
                    ?: error(
                        "No frozen question id for topic=${topic.id} practiceIndex=$index. " +
                            "New questions must be given a new explicit id in QuestionIds " +
                            "(never a reused or position-derived one)."
                    )
                add(
                    ExamQuestion(
                        id = id,
                        topicId = topic.id,
                        level = topic.level,
                        term = topic.term,
                        topicTitle = topic.title,
                        contentKey = topic.contentKey,
                        prompt = question.prompt,
                        options = question.options,
                        correctIndex = question.correctIndex,
                        explanation = question.explanation,
                        revision = 1
                    )
                )
            }
        }
        // Fail fast if the bank no longer covers the frozen registry exactly:
        // a dropped lesson item must surface here, not as a silently missing
        // question that bookmarks/wrong-answer records still point at.
        val builtIds = map { it.id }.toSet()
        val missing = QuestionIds.all.filter { it !in builtIds }
        check(missing.isEmpty()) {
            "Question bank is missing ${missing.size} frozen id(s): ${missing.take(5)}"
        }
        check(size == QuestionIds.all.size) {
            "Question bank size $size does not match frozen registry size ${QuestionIds.all.size}"
        }
    }

    /**
     * Revision-aware registry over [all]: (id, revision) → exact content.
     * Every existing question is registered at revision 1, and the Stage
     * 6.2-D.3C revision-2 replacements ([questionRevision2Replacements]) are
     * registered on top. Registration is append-only and fails loudly on a
     * duplicate (id, revision) pair, so a frozen revision can never be
     * silently overwritten.
     */
    val revisions: QuestionRevisionRegistry = buildQuestionRevisionRegistry(all)
        .also { registry ->
            questionRevision2Replacements.forEach { replacement ->
                val original = registry.byIdAndRevision(replacement.id, 1)
                    ?: error("Revision-2 replacement names an unknown question id: ${replacement.id}")
                check(
                    replacement.topicId == original.topicId &&
                        replacement.level == original.level &&
                        replacement.term == original.term &&
                        replacement.topicTitle == original.topicTitle &&
                        replacement.contentKey == original.contentKey
                ) {
                    "Revision-2 replacement drifts out of scope for id=${replacement.id}"
                }
                registry.register(replacement)
            }
        }

    /**
     * The current (newest) revision of every question, in [all] order: the
     * frozen revision-1 bank with each Stage 6.2-D.3C replacement swapped
     * for its revision-2 content. [all] itself is never mutated — it stays
     * the byte-identical frozen record of what every id originally meant,
     * which is what historical (id, revision 1) records resolve against.
     * Selection ([forLevel], [forBoard], [paper]) draws from here, so new
     * papers and quizzes present the current revision of every question.
     */
    val current: List<ExamQuestion> = all.map { revisions.byId(it.id)!! }

    /**
     * Legacy id-only lookup, preserved unchanged for existing callers
     * (bookmarks, wrong-answer records, the revision screen). Returns the current
     * (highest) revision for [id] — revision 2 for the Stage 6.2-D.3C
     * replacements, revision 1 otherwise — or null for an unknown id. New
     * code that needs an exact historical
     * revision should use [byIdAndRevision] instead.
     */
    fun byId(id: String): ExamQuestion? = revisions.byId(id)

    /**
     * Revision-aware lookup: the exact content registered for ([id],
     * [revision]), or null when the id or that revision is unknown. Existing
     * questions all resolve at revision 1.
     */
    fun byIdAndRevision(id: String, revision: Int): ExamQuestion? =
        revisions.byIdAndRevision(id, revision)

    val size: Int get() = all.size

    /** Every current-revision question from the given class level. */
    fun forLevel(level: String): List<ExamQuestion> = current.filter { it.level == level }

    /** Every current-revision question in scope for a board (the levels that board examines). */
    fun forBoard(board: ExamBoard): List<ExamQuestion> = current.filter { it.level in board.levels }

    /**
     * Builds a paper for [board]: a deterministic shuffle of the in-scope
     * current-revision bank truncated to the board's objective count. A
     * fixed [seed] makes the paper reproducible (used by the simulator's
     * re-runs and by the unit tests).
     */
    fun paper(board: ExamBoard, seed: Long = 0L): List<ExamQuestion> {
        val pool = forBoard(board)
        if (pool.size <= board.objectiveCount) return pool
        return pool.shuffled(Random(seed)).take(board.objectiveCount)
    }
}
