package com.chemai.learn.ui.screens.home

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chemai.learn.R
import com.chemai.learn.chem.content.curriculum.ChemTopic
import com.chemai.learn.data.prefs.ThemeMode
import com.chemai.learn.ui.AppViewModelProvider
import com.chemai.learn.ui.components.ChemCard
import com.chemai.learn.ui.components.ChemPill
import com.chemai.learn.ui.components.GradientHero
import com.chemai.learn.ui.components.InfoBanner
import com.chemai.learn.ui.components.ProgressRing
import com.chemai.learn.ui.components.SectionHeader
import com.chemai.learn.ui.learning.DashboardState
import com.chemai.learn.ui.learning.LearningViewModel
import com.chemai.learn.ui.navigation.ChemDestination
import com.chemai.learn.ui.theme.ChemAccent
import com.chemai.learn.ui.theme.ChemAccents
import com.chemai.learn.ui.theme.ChemAiMetrics
import com.chemai.learn.ui.theme.ChemAiPalette

/**
 * The personalised study dashboard. Greets the student, surfaces the offline
 * learning state (streak, progress, due reviews, recommendations) and keeps the
 * quick-access entry points to the other sections.
 */
@Composable
fun HomeScreen(
    themeMode: ThemeMode,
    onCycleTheme: () -> Unit,
    onOpenTutor: () -> Unit,
    onOpenCalculator: () -> Unit,
    onNavigate: (ChemDestination) -> Unit,
    onOpenLesson: (String) -> Unit,
    onOpenReview: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: LearningViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val dashboard by viewModel.dashboard.collectAsStateWithLifecycle()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = ChemAiMetrics.ScreenGutter),
        verticalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingLg)
    ) {
        Spacer(Modifier.height(ChemAiMetrics.SpacingSm))

        GradientHero(modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(ChemAiMetrics.SpacingXl)) {
                Text(
                    text = stringResource(R.string.home_greeting),
                    style = MaterialTheme.typography.headlineMedium,
                    color = ChemAiPalette.Ink
                )
                Spacer(Modifier.height(ChemAiMetrics.SpacingXs))
                Text(
                    text = stringResource(R.string.home_tagline),
                    style = MaterialTheme.typography.bodyLarge,
                    color = ChemAiPalette.InkSoft
                )
            }
        }

        StudyDashboard(
            state = dashboard,
            onOpenLesson = onOpenLesson,
            onOpenReview = onOpenReview,
            onStartLearning = { onNavigate(ChemDestination.Learn) }
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = stringResource(R.string.home_appearance),
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            AssistChip(
                onClick = onCycleTheme,
                label = { Text(themeModeLabel(themeMode)) }
            )
        }

        SectionHeader(title = stringResource(R.string.home_quick_access))

        QuickAccessGrid(onNavigate = onNavigate)

        ChemCard(
            modifier = Modifier.fillMaxWidth(),
            accent = ChemAccents.Mint,
            onClick = onOpenCalculator
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingMd)
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_science),
                    contentDescription = null,
                    tint = ChemAiPalette.InkSoft
                )
                Column {
                    Text(
                        text = stringResource(R.string.calculator_title),
                        style = MaterialTheme.typography.titleMedium,
                        color = ChemAiPalette.Ink
                    )
                    Text(
                        text = stringResource(R.string.home_calculator_subtitle),
                        style = MaterialTheme.typography.bodyMedium,
                        color = ChemAiPalette.InkMuted
                    )
                }
            }
        }

        ChemCard(
            modifier = Modifier.fillMaxWidth(),
            accent = ChemAccents.Sky,
            onClick = onOpenTutor
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingMd)
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_science),
                    contentDescription = null,
                    tint = ChemAiPalette.InkSoft
                )
                Column {
                    Text(
                        text = stringResource(R.string.home_tutor_title),
                        style = MaterialTheme.typography.titleMedium,
                        color = ChemAiPalette.Ink
                    )
                    Text(
                        text = stringResource(R.string.home_tutor_subtitle),
                        style = MaterialTheme.typography.bodyMedium,
                        color = ChemAiPalette.InkMuted
                    )
                }
            }
        }

        InfoBanner(title = stringResource(R.string.home_offline_note))

        Spacer(Modifier.height(ChemAiMetrics.SpacingLg))
    }
}

@Composable
private fun StudyDashboard(
    state: DashboardState,
    onOpenLesson: (String) -> Unit,
    onOpenReview: () -> Unit,
    onStartLearning: () -> Unit
) {
    SectionHeader(title = stringResource(R.string.dashboard_title))

    // Overview: streak + overall progress.
    ChemCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingXl)
        ) {
            ProgressRing(progress = state.overallProgress, accent = ChemAccents.Mint)
            Column(verticalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingXs)) {
                Text(
                    text = stringResource(R.string.dashboard_streak),
                    style = MaterialTheme.typography.labelMedium,
                    color = ChemAiPalette.InkMuted
                )
                Text(
                    text = stringResource(R.string.dashboard_days, state.streak),
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = stringResource(
                        R.string.dashboard_progress_label,
                        state.completedCount,
                        state.totalTopics
                    ),
                    style = MaterialTheme.typography.bodyMedium,
                    color = ChemAiPalette.InkMuted
                )
            }
        }
    }

    // Today's reviews.
    ChemCard(
        modifier = Modifier.fillMaxWidth(),
        accent = ChemAccents.Sky,
        onClick = onOpenReview
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.dashboard_reviews_title),
                    style = MaterialTheme.typography.titleMedium,
                    color = ChemAiPalette.Ink
                )
                Text(
                    text = if (state.dueCount > 0) {
                        stringResource(R.string.dashboard_reviews_due, state.dueCount)
                    } else {
                        stringResource(R.string.dashboard_reviews_none)
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = ChemAiPalette.InkMuted
                )
            }
            ChemPill(text = state.dueCount.toString())
        }
    }

    if (state.overallProgress == 0f && state.recentTopics.isEmpty()) {
        ChemCard(modifier = Modifier.fillMaxWidth(), onClick = onStartLearning) {
            Text(
                text = stringResource(R.string.dashboard_start),
                style = MaterialTheme.typography.titleMedium,
                color = ChemAiPalette.Ink
            )
            Spacer(Modifier.height(ChemAiMetrics.SpacingXs))
            Text(
                text = stringResource(R.string.dashboard_start_hint),
                style = MaterialTheme.typography.bodyMedium,
                color = ChemAiPalette.InkMuted
            )
        }
        return
    }

    state.continueTopic?.let { topic ->
        DashboardTopicCard(
            label = stringResource(R.string.dashboard_continue),
            topic = topic,
            accent = ChemAccents.Mint,
            onClick = { onOpenLesson(topic.id) }
        )
    }

    state.recommended?.let { topic ->
        DashboardTopicCard(
            label = stringResource(R.string.dashboard_recommended),
            topic = topic,
            accent = ChemAccents.Lavender,
            onClick = { onOpenLesson(topic.id) }
        )
    }

    if (state.weakTopics.isNotEmpty()) {
        SectionHeader(title = stringResource(R.string.dashboard_weak))
        state.weakTopics.forEach { topic ->
            CompactTopicRow(
                topic = topic,
                tag = state.masteryByKey[topic.contentKey]?.label,
                onClick = { onOpenLesson(topic.id) }
            )
        }
    }

    if (state.recentTopics.isNotEmpty()) {
        SectionHeader(title = stringResource(R.string.dashboard_recent))
        state.recentTopics.forEach { topic ->
            CompactTopicRow(
                topic = topic,
                tag = null,
                onClick = { onOpenLesson(topic.id) }
            )
        }
    }
}

@Composable
private fun DashboardTopicCard(
    label: String,
    topic: ChemTopic,
    accent: ChemAccent,
    onClick: () -> Unit
) {
    ChemCard(modifier = Modifier.fillMaxWidth(), accent = accent, onClick = onClick) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = ChemAiPalette.InkMuted
        )
        Spacer(Modifier.height(ChemAiMetrics.SpacingXs))
        Text(
            text = topic.title,
            style = MaterialTheme.typography.titleMedium,
            color = ChemAiPalette.Ink
        )
        if (topic.subtopics.isNotEmpty()) {
            Text(
                text = topic.subtopics.first(),
                style = MaterialTheme.typography.bodySmall,
                color = ChemAiPalette.InkMuted,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun CompactTopicRow(topic: ChemTopic, tag: String?, onClick: () -> Unit) {
    ChemCard(modifier = Modifier.fillMaxWidth(), onClick = onClick) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = topic.title,
                style = MaterialTheme.typography.titleSmall,
                color = ChemAiPalette.Ink,
                modifier = Modifier.weight(1f)
            )
            if (tag != null) {
                ChemPill(text = tag)
            }
        }
    }
}

private data class QuickCard(
    val destination: ChemDestination,
    @StringRes val titleRes: Int,
    @StringRes val subtitleRes: Int,
    val accent: ChemAccent
)

@Composable
private fun QuickAccessGrid(onNavigate: (ChemDestination) -> Unit) {
    val cards = listOf(
        QuickCard(ChemDestination.Learn, R.string.learn_title, R.string.learn_subtitle, ChemAccents.Mint),
        QuickCard(ChemDestination.Balance, R.string.balance_title, R.string.balance_subtitle, ChemAccents.Lavender),
        QuickCard(ChemDestination.Practice, R.string.practice_title, R.string.practice_subtitle, ChemAccents.Coral),
        QuickCard(ChemDestination.Progress, R.string.progress_title, R.string.progress_subtitle, ChemAccents.Sky)
    )

    Column(verticalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingMd)) {
        cards.chunked(2).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingMd)) {
                row.forEach { card ->
                    ChemCard(
                        modifier = Modifier
                            .weight(1f)
                            .height(150.dp),
                        accent = card.accent,
                        onClick = { onNavigate(card.destination) }
                    ) {
                        Icon(
                            painter = painterResource(card.destination.iconRes),
                            contentDescription = null,
                            tint = ChemAiPalette.InkSoft
                        )
                        Spacer(Modifier.height(ChemAiMetrics.SpacingSm))
                        Text(
                            text = stringResource(card.titleRes),
                            style = MaterialTheme.typography.titleSmall,
                            color = ChemAiPalette.Ink
                        )
                        Text(
                            text = stringResource(card.subtitleRes),
                            style = MaterialTheme.typography.bodySmall,
                            color = ChemAiPalette.InkMuted,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                if (row.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun themeModeLabel(mode: ThemeMode): String = stringResource(
    when (mode) {
        ThemeMode.SYSTEM -> R.string.theme_system
        ThemeMode.LIGHT -> R.string.theme_light
        ThemeMode.DARK -> R.string.theme_dark
    }
)
