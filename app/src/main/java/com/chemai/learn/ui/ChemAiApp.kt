package com.chemai.learn.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.chemai.learn.data.prefs.ThemeMode
import com.chemai.learn.ui.navigation.ChemBottomBar
import com.chemai.learn.ui.navigation.ChemDestination
import com.chemai.learn.ui.navigation.ChemRoutes
import com.chemai.learn.ui.screens.balance.BalanceScreen
import com.chemai.learn.ui.screens.home.HomeScreen
import com.chemai.learn.ui.screens.learn.LearnScreen
import com.chemai.learn.ui.screens.practice.PracticeScreen
import com.chemai.learn.ui.screens.progress.ProgressScreen
import com.chemai.learn.ui.screens.tutor.TutorScreen
import com.chemai.learn.ui.theme.ChemAiPalette

/**
 * Root composable: hosts the bottom navigation and the navigation graph.
 * The bottom bar is hidden on secondary screens (e.g. the AI tutor).
 */
@Composable
fun ChemAiApp(
    themeMode: ThemeMode,
    onCycleTheme: () -> Unit
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination
    val showBottomBar = currentDestination?.hierarchy?.any {
        it.route in ChemDestination.bottomBarRoutes
    } == true

    Scaffold(
        containerColor = ChemAiPalette.Surface,
        bottomBar = {
            if (showBottomBar) {
                ChemBottomBar(navController = navController)
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = ChemDestination.startRoute,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(ChemDestination.Home.route) {
                HomeScreen(
                    themeMode = themeMode,
                    onCycleTheme = onCycleTheme,
                    onOpenTutor = { navController.navigate(ChemRoutes.TUTOR) },
                    onNavigate = { destination ->
                        navController.navigate(destination.route) { launchSingleTop = true }
                    }
                )
            }
            composable(ChemDestination.Learn.route) { LearnScreen() }
            composable(ChemDestination.Balance.route) { BalanceScreen() }
            composable(ChemDestination.Practice.route) { PracticeScreen() }
            composable(ChemDestination.Progress.route) { ProgressScreen() }
            composable(ChemRoutes.TUTOR) {
                TutorScreen(onBack = { navController.popBackStack() })
            }
        }
    }
}
