package com.chemai.learn.ui.navigation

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
