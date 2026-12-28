package com.chemai.learn.chem.content.exam

import com.chemai.learn.chem.content.curriculum.ChemTopic
import com.chemai.learn.chem.content.curriculum.CurriculumCatalog
import com.chemai.learn.domain.exam.ExamBoard
import kotlin.random.Random

/**
 * One objective (multiple-choice) examination question together with the topic
 * it came from. The [id] is stable ("<topicId>#<index>") so bookmarks, wrong
 * answers and analytics can refer back to the exact question offline.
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
    val explanation: String
)

/**
 * The structured examination question bank, built directly from the 120
 * topic-specific lessons (each contributes its four practice questions, with
 * their answer explanations). It is entirely offline static data, so it works
 * with no network connection. Papers are drawn per board from the appropriate
 * class levels.
 */
object ExamQuestionBank {

    val all: List<ExamQuestion> = buildList {
        CurriculumCatalog.topics.forEach { topic: ChemTopic ->
            CurriculumCatalog.practiceFor(topic).forEachIndexed { index, question ->
                add(
                    ExamQuestion(
                        id = "${topic.id}#$index",
                        topicId = topic.id,
                        level = topic.level,
                        term = topic.term,
                        topicTitle = topic.title,
                        contentKey = topic.contentKey,
                        prompt = question.prompt,
                        options = question.options,
                        correctIndex = question.correctIndex,
                        explanation = question.explanation
                    )
                )
            }
        }
    }

    private val byId: Map<String, ExamQuestion> = all.associateBy { it.id }

    val size: Int get() = all.size

    fun byId(id: String): ExamQuestion? = byId[id]

    /** Every question from the given class level. */
    fun forLevel(level: String): List<ExamQuestion> = all.filter { it.level == level }

    /** Every question in scope for a board (the levels that board examines). */
    fun forBoard(board: ExamBoard): List<ExamQuestion> = all.filter { it.level in board.levels }

    /**
     * Builds a paper for [board]: a deterministic shuffle of the in-scope bank
     * truncated to the board's objective count. A fixed [seed] makes the paper
     * reproducible (used by the simulator's re-runs and by the unit tests).
     */
    fun paper(board: ExamBoard, seed: Long = 0L): List<ExamQuestion> {
        val pool = forBoard(board)
        if (pool.size <= board.objectiveCount) return pool
        return pool.shuffled(Random(seed)).take(board.objectiveCount)
    }
}
