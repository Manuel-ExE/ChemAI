package com.chemai.learn.ui.navigation

import androidx.compose.foundation.layout.height
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.currentBackStackEntryAsState
import com.chemai.learn.ui.theme.ChemAiMetrics
import com.chemai.learn.ui.theme.ChemAiPalette

/**
 * Modern rounded bottom navigation. 72dp tall, matching the iWill reference.
 */
@Composable
fun ChemBottomBar(navController: NavController) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    NavigationBar(
        modifier = Modifier.height(ChemAiMetrics.NavHeight),
        containerColor = ChemAiPalette.Surface,
        tonalElevation = 0.dp
    ) {
        ChemDestination.entries.forEach { destination ->
            val selected = currentDestination?.hierarchy?.any { it.route == destination.route } == true
            NavigationBarItem(
                selected = selected,
                onClick = {
                    if (!selected) {
                        navController.navigate(destination.route) {
                            popUpTo(ChemDestination.startRoute) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                },
                icon = {
                    Icon(
                        painter = painterResource(destination.iconRes),
                        contentDescription = stringResource(destination.labelRes)
                    )
                },
                label = { Text(stringResource(destination.labelRes)) },
                alwaysShowLabel = true,
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = ChemAiPalette.Ink,
                    selectedTextColor = ChemAiPalette.Ink,
                    indicatorColor = ChemAiPalette.PrimaryMintIndicator,
                    unselectedIconColor = ChemAiPalette.InkMuted,
                    unselectedTextColor = ChemAiPalette.InkMuted
                )
            )
        }
    }
}
