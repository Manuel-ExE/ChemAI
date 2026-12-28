package com.chemai.learn.ui.screens.curriculum

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chemai.learn.R
import com.chemai.learn.chem.content.curriculum.ChemTopic
import com.chemai.learn.chem.content.curriculum.CurriculumCatalog
import com.chemai.learn.domain.mastery.MasteryLevel
import com.chemai.learn.ui.AppViewModelProvider
import com.chemai.learn.ui.components.ChemCard
import com.chemai.learn.ui.components.ChemPill
import com.chemai.learn.ui.components.ChemSegmentedTabs
import com.chemai.learn.ui.components.ChemTopBar
import com.chemai.learn.ui.components.SectionHeader
import com.chemai.learn.ui.learning.LearningViewModel
import com.chemai.learn.ui.theme.ChemAiMetrics
import com.chemai.learn.ui.theme.ChemAiPalette

/**
 * The structured curriculum browser: SS1–SS3 → term → topic. Each topic shows
 * its mastery badge so the student can see where they stand offline.
 */
@Composable
fun CurriculumScreen(
    onOpenLesson: (String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: LearningViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val dashboard by viewModel.dashboard.collectAsStateWithLifecycle()

    val levels = CurriculumCatalog.levels
    var level by rememberSaveable { mutableStateOf(levels.first()) }
    val terms = remember(level) { CurriculumCatalog.termsFor(level) }
    var term by rememberSaveable(level) { mutableStateOf(terms.firstOrNull().orEmpty()) }
    val topics = remember(level, term) { CurriculumCatalog.topicsFor(level, term) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = ChemAiMetrics.ScreenGutter),
        verticalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingLg)
    ) {
        Spacer(Modifier.height(ChemAiMetrics.SpacingSm))
        ChemTopBar(title = stringResource(R.string.curriculum_title), onBack = onBack)

        Text(
            text = stringResource(R.string.curriculum_subtitle),
            style = MaterialTheme.typography.bodyLarge,
            color = ChemAiPalette.InkMuted
        )

        ChemSegmentedTabs(
            options = levels,
            selectedIndex = levels.indexOf(level).coerceAtLeast(0),
            onSelect = { level = levels[it] }
        )

        if (terms.isNotEmpty()) {
            ChemSegmentedTabs(
                options = terms,
                selectedIndex = terms.indexOf(term).coerceAtLeast(0),
                onSelect = { term = terms[it] }
            )
        }

        SectionHeader(
            title = stringResource(R.string.curriculum_topics, topics.size)
        )

        if (topics.isEmpty()) {
            ChemCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = stringResource(R.string.curriculum_empty),
                    style = MaterialTheme.typography.bodyMedium,
                    color = ChemAiPalette.InkMuted
                )
            }
        } else {
            topics.forEachIndexed { index, topic ->
                TopicRow(
                    index = index + 1,
                    topic = topic,
                    mastery = dashboard.masteryByKey[topic.contentKey],
                    onClick = { onOpenLesson(topic.id) }
                )
            }
        }

        Spacer(Modifier.height(ChemAiMetrics.SpacingLg))
    }
}

@Composable
private fun TopicRow(
    index: Int,
    topic: ChemTopic,
    mastery: MasteryLevel?,
    onClick: () -> Unit
) {
    ChemCard(modifier = Modifier.fillMaxWidth(), onClick = onClick) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = "$index. ${topic.title}",
                    style = MaterialTheme.typography.titleMedium,
                    color = ChemAiPalette.Ink
                )
                Spacer(Modifier.height(ChemAiMetrics.SpacingXs))
                Text(
                    text = topic.subtopics.take(3).joinToString(" • "),
                    style = MaterialTheme.typography.bodySmall,
                    color = ChemAiPalette.InkMuted,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                if (topic.prerequisites.isNotEmpty()) {
                    Spacer(Modifier.height(ChemAiMetrics.SpacingSm))
                    ChemPill(text = stringResource(R.string.curriculum_needs, topic.prerequisites.size))
                }
            }
            Spacer(Modifier.width(ChemAiMetrics.SpacingMd))
            Text(
                text = (mastery ?: MasteryLevel.NOT_STARTED).label,
                style = MaterialTheme.typography.labelMedium,
                color = if (mastery == null) ChemAiPalette.InkMuted else ChemAiPalette.Success
            )
        }
    }
}
