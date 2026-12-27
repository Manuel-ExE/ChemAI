package com.chemai.learn.ui.navigation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.chemai.learn.R

/**
 * Top-level destinations shown in the bottom navigation bar.
 * Additional screens (periodic table, flashcards, AI tutor, formula library,
 * equation balancer detail) are reachable from within these sections rather
 * than crowding the bar.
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
}
