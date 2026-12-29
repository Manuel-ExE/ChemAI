package com.chemai.learn.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.chemai.learn.data.prefs.ThemeMode
import com.chemai.learn.ui.navigation.ChemBottomBar
import com.chemai.learn.ui.navigation.ChemDestination
import com.chemai.learn.ui.navigation.ChemRoutes
import com.chemai.learn.ui.screens.balance.BalanceScreen
import com.chemai.learn.ui.screens.calculator.CalculatorScreen
import com.chemai.learn.ui.screens.curriculum.CurriculumScreen
import com.chemai.learn.ui.screens.exam.ExamHubScreen
import com.chemai.learn.ui.screens.exam.ExamPrepScreen
import com.chemai.learn.ui.screens.exam.ExamSessionScreen
import com.chemai.learn.ui.screens.home.HomeScreen
import com.chemai.learn.ui.screens.learn.LearnScreen
import com.chemai.learn.ui.screens.learn.LearnToolScreen
import com.chemai.learn.ui.screens.lesson.LessonScreen
import com.chemai.learn.ui.screens.lesson.TopicQuizScreen
import com.chemai.learn.ui.screens.practical.PracticalScreen
import com.chemai.learn.ui.screens.practice.PracticeHubScreen
import com.chemai.learn.ui.screens.practice.PracticeScreen
import com.chemai.learn.ui.screens.progress.ProgressScreen
import com.chemai.learn.ui.screens.review.ReviewScreen
import com.chemai.learn.ui.screens.revision.RevisionScreen
import com.chemai.learn.ui.screens.tutor.TutorScreen
import com.chemai.learn.ui.theme.ChemAiPalette

/**
 * Root composable: hosts the bottom navigation and the navigation graph.
 * The bottom bar is hidden on secondary screens (e.g. the AI tutor and the
 * calculator) which are reached from the dashboard or the Learn hub.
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
                    onOpenCalculator = { navController.navigate(ChemRoutes.CALCULATOR) },
                    onNavigate = { destination ->
                        navController.navigate(destination.route) { launchSingleTop = true }
                    },
                    onOpenLesson = { topicId -> navController.navigate(ChemRoutes.lesson(topicId)) },
                    onOpenReview = { navController.navigate(ChemRoutes.REVIEW) }
                )
            }
            composable(ChemDestination.Learn.route) {
                LearnScreen(
                    onOpenTool = { tool -> navController.navigate(ChemRoutes.learnTool(tool)) },
                    onOpenCurriculum = { navController.navigate(ChemRoutes.CURRICULUM) },
                    onOpenReview = { navController.navigate(ChemRoutes.REVIEW) },
                    onOpenExam = { navController.navigate(ChemRoutes.EXAM_HUB) },
                    onOpenPractical = { navController.navigate(ChemRoutes.PRACTICAL) }
                )
            }
            composable(ChemDestination.Balance.route) { BalanceScreen() }
            composable(ChemDestination.Practice.route) { PracticeScreen() }
            composable(ChemDestination.Progress.route) { ProgressScreen() }
            composable(ChemRoutes.TUTOR) {
                TutorScreen(onBack = { navController.popBackStack() })
            }
            composable(ChemRoutes.CALCULATOR) {
                CalculatorScreen(onBack = { navController.popBackStack() })
            }
            composable(ChemRoutes.CURRICULUM) {
                CurriculumScreen(
                    onOpenLesson = { topicId -> navController.navigate(ChemRoutes.lesson(topicId)) },
                    onBack = { navController.popBackStack() }
                )
            }
            composable(ChemRoutes.REVIEW) {
                ReviewScreen(onBack = { navController.popBackStack() })
            }
            composable(ChemRoutes.EXAM_HUB) {
                ExamHubScreen(
                    onBack = { navController.popBackStack() },
                    onStartExam = { board -> navController.navigate(ChemRoutes.examSession(board)) },
                    onOpenPrep = { navController.navigate(ChemRoutes.EXAM_PREP) },
                    onOpenRevision = { navController.navigate(ChemRoutes.REVISION) },
                    onOpenPractice = { navController.navigate(ChemRoutes.PRACTICE_HUB) }
                )
            }
            composable(ChemRoutes.EXAM_PREP) {
                ExamPrepScreen(
                    onBack = { navController.popBackStack() },
                    onOpenExam = { navController.navigate(ChemRoutes.EXAM_HUB) },
                    onOpenRevision = { navController.navigate(ChemRoutes.REVISION) },
                    onOpenPractical = { navController.navigate(ChemRoutes.PRACTICAL) }
                )
            }
            composable(ChemRoutes.PRACTICAL) {
                PracticalScreen(onBack = { navController.popBackStack() })
            }
            composable(ChemRoutes.REVISION) {
                RevisionScreen(
                    onBack = { navController.popBackStack() },
                    onOpenTopic = { topicId -> navController.navigate(ChemRoutes.lesson(topicId)) }
                )
            }
            composable(ChemRoutes.PRACTICE_HUB) {
                PracticeHubScreen(
                    onBack = { navController.popBackStack() },
                    onOpenTopic = { topicId -> navController.navigate(ChemRoutes.quiz(topicId)) },
                    onOpenRevision = { navController.navigate(ChemRoutes.REVISION) },
                    onOpenExam = { navController.navigate(ChemRoutes.EXAM_HUB) }
                )
            }
            composable(
                route = ChemRoutes.EXAM_SESSION_PATTERN,
                arguments = listOf(navArgument(ChemRoutes.ARG_BOARD) { type = NavType.StringType })
            ) { entry ->
                val board = entry.arguments?.getString(ChemRoutes.ARG_BOARD).orEmpty()
                ExamSessionScreen(
                    board = board,
                    onBack = { navController.popBackStack() },
                    onOpenPrep = { navController.navigate(ChemRoutes.EXAM_PREP) }
                )
            }
            composable(
                route = ChemRoutes.LESSON_PATTERN,
                arguments = listOf(navArgument(ChemRoutes.ARG_TOPIC_ID) { type = NavType.StringType })
            ) { entry ->
                val topicId = entry.arguments?.getString(ChemRoutes.ARG_TOPIC_ID).orEmpty()
                LessonScreen(
                    topicId = topicId,
                    onBack = { navController.popBackStack() },
                    onOpenLesson = { id -> navController.navigate(ChemRoutes.lesson(id)) },
                    onStartQuiz = { id -> navController.navigate(ChemRoutes.quiz(id)) },
                    onOpenReview = { navController.navigate(ChemRoutes.REVIEW) }
                )
            }
            composable(
                route = ChemRoutes.QUIZ_PATTERN,
                arguments = listOf(navArgument(ChemRoutes.ARG_TOPIC_ID) { type = NavType.StringType })
            ) { entry ->
                val topicId = entry.arguments?.getString(ChemRoutes.ARG_TOPIC_ID).orEmpty()
                TopicQuizScreen(topicId = topicId, onBack = { navController.popBackStack() })
            }
            composable(
                route = ChemRoutes.LEARN_TOOL_PATTERN,
                arguments = listOf(navArgument(ChemRoutes.ARG_LEARN_TOOL) { type = NavType.StringType })
            ) { entry ->
                val tool = entry.arguments?.getString(ChemRoutes.ARG_LEARN_TOOL).orEmpty()
                LearnToolScreen(tool = tool, onBack = { navController.popBackStack() })
            }
        }
    }
}
