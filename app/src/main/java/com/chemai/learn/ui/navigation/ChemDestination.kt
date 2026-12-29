package com.chemai.learn.ui.navigation

import android.net.Uri
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.chemai.learn.R

/**
 * Top-level destinations shown in the bottom navigation bar.
 * Additional screens (calculator, lessons, glossary, elements, flashcards, the
 * AI tutor, formula library, equation balancer detail) are reachable from
 * within these sections rather than crowding the bar.
 */
enum class ChemDestination(
    val route: String,
    @StringRes val labelRes: Int,
    @DrawableRes val iconRes: Int
) {
    Home("home", R.string.nav_home, R.drawable.ic_home),
    Learn("learn", R.string.nav_learn, R.drawable.ic_learn),
    Balance("balance", R.string.nav_balance, R.drawable.ic_balance),
    Practice("practice", R.string.nav_practice, R.drawable.ic_practice),
    Progress("progress", R.string.nav_progress, R.drawable.ic_progress);

    companion object {
        val startRoute: String = Home.route
        val bottomBarRoutes: List<String> = entries.map { it.route }
    }
}

/** Routes that are NOT part of the bottom bar. */
object ChemRoutes {
    const val TUTOR = "tutor"
    const val CALCULATOR = "calculator"
    const val CURRICULUM = "curriculum"
    const val REVIEW = "review"

    // Stage 5 — examination preparation.
    const val EXAM_HUB = "exam"
    const val EXAM_PREP = "exam/prep"
    const val ARG_BOARD = "board"
    const val EXAM_SESSION_PATTERN = "exam/session/{$ARG_BOARD}"
    fun examSession(board: String): String = "exam/session/$board"

    // Stage 5 — practical chemistry module and revision (bookmarks / wrong answers).
    const val PRACTICAL = "practical"
    const val REVISION = "revision"

    // Stage 5 — topic-based / targeted practice hub.
    const val PRACTICE_HUB = "practice/hub"

    // Structured curriculum → a single lesson, parameterised by topic id.
    const val ARG_TOPIC_ID = "topicId"
    const val LESSON_PATTERN = "lesson/{$ARG_TOPIC_ID}"
    fun lesson(topicId: String): String = "lesson/${Uri.encode(topicId)}"

    // Topic quiz, parameterised by the same topic id.
    const val QUIZ_PATTERN = "quiz/{$ARG_TOPIC_ID}"
    fun quiz(topicId: String): String = "quiz/${Uri.encode(topicId)}"

    // Learn hub tools, opened through a single parameterised route.
    private const val LEARN_TOOL_BASE = "learn/tool"
    const val ARG_LEARN_TOOL = "tool"
    const val LEARN_TOOL_PATTERN = "$LEARN_TOOL_BASE/{$ARG_LEARN_TOOL}"

    fun learnTool(tool: String): String = "$LEARN_TOOL_BASE/$tool"

    const val TOOL_NOTES = "notes"
    const val TOOL_LESSONS = "lessons"
    const val TOOL_GLOSSARY = "glossary"
    const val TOOL_ELEMENTS = "elements"
    const val TOOL_REACTIONS = "reactions"
    const val TOOL_FORMULAS = "formulas"
}
