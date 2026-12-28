package com.chemai.learn.ui.screens.review

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chemai.learn.R
import com.chemai.learn.domain.srs.ReviewRating
import com.chemai.learn.ui.AppViewModelProvider
import com.chemai.learn.ui.components.ChemCard
import com.chemai.learn.ui.components.ChemPrimaryButton
import com.chemai.learn.ui.components.ChemTopBar
import com.chemai.learn.ui.components.SectionHeader
import com.chemai.learn.ui.theme.ChemAccent
import com.chemai.learn.ui.theme.ChemAccents
import com.chemai.learn.ui.theme.ChemAiMetrics
import com.chemai.learn.ui.theme.ChemAiPalette

/**
 * The daily spaced-repetition review. Shows the cards due today, one at a time,
 * with Again / Hard / Good / Easy grading. Scheduling is persisted by the
 * repository, so progress survives app restarts.
 */
@Composable
fun ReviewScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ReviewViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = ChemAiMetrics.ScreenGutter),
        verticalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingLg)
    ) {
        Spacer(Modifier.height(ChemAiMetrics.SpacingSm))
        ChemTopBar(title = stringResource(R.string.review_title), onBack = onBack)

        when {
            state.loading -> Text(
                text = stringResource(R.string.review_loading),
                style = MaterialTheme.typography.bodyLarge,
                color = ChemAiPalette.InkMuted
            )

            state.finished && state.total == 0 -> {
                SectionHeader(title = stringResource(R.string.review_all_done))
                Text(
                    text = stringResource(R.string.review_none_due),
                    style = MaterialTheme.typography.bodyLarge,
                    color = ChemAiPalette.InkMuted
                )
            }

            state.finished -> {
                SectionHeader(title = stringResource(R.string.review_all_done))
                Text(
                    text = stringResource(R.string.review_summary, state.reviewed),
                    style = MaterialTheme.typography.bodyLarge,
                    color = ChemAiPalette.InkMuted
                )
                ChemPrimaryButton(
                    text = stringResource(R.string.review_done_button),
                    modifier = Modifier.fillMaxWidth(),
                    onClick = onBack
                )
            }

            else -> {
                val card = state.current
                if (card != null) {
                    Text(
                        text = stringResource(R.string.review_progress, state.position + 1, state.total),
                        style = MaterialTheme.typography.labelMedium,
                        color = ChemAiPalette.InkMuted
                    )

                    var revealed by remember(card.cardId) { mutableStateOf(false) }

                    ChemCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(220.dp),
                        onClick = { revealed = !revealed }
                    ) {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = card.front,
                                    style = MaterialTheme.typography.titleLarge,
                                    textAlign = TextAlign.Center,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(Modifier.height(ChemAiMetrics.SpacingMd))
                                Text(
                                    text = if (revealed) card.back else stringResource(R.string.review_tap),
                                    style = if (revealed) {
                                        MaterialTheme.typography.bodyLarge
                                    } else {
                                        MaterialTheme.typography.bodySmall
                                    },
                                    fontWeight = if (revealed) FontWeight.SemiBold else FontWeight.Normal,
                                    textAlign = TextAlign.Center,
                                    color = if (revealed) ChemAiPalette.Success else ChemAiPalette.InkMuted
                                )
                            }
                        }
                    }

                    if (revealed) {
                        Text(
                            text = stringResource(R.string.review_grade_prompt),
                            style = MaterialTheme.typography.bodyMedium,
                            color = ChemAiPalette.InkMuted
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingMd)
                        ) {
                            RatingButton(
                                label = stringResource(R.string.review_again),
                                accent = ChemAccents.Coral,
                                modifier = Modifier.weight(1f),
                                onClick = { viewModel.grade(ReviewRating.AGAIN) }
                            )
                            RatingButton(
                                label = stringResource(R.string.review_hard),
                                accent = ChemAccents.Peach,
                                modifier = Modifier.weight(1f),
                                onClick = { viewModel.grade(ReviewRating.HARD) }
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingMd)
                        ) {
                            RatingButton(
                                label = stringResource(R.string.review_good),
                                accent = ChemAccents.Mint,
                                modifier = Modifier.weight(1f),
                                onClick = { viewModel.grade(ReviewRating.GOOD) }
                            )
                            RatingButton(
                                label = stringResource(R.string.review_easy),
                                accent = ChemAccents.Sage,
                                modifier = Modifier.weight(1f),
                                onClick = { viewModel.grade(ReviewRating.EASY) }
                            )
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(ChemAiMetrics.SpacingLg))
    }
}

@Composable
private fun RatingButton(
    label: String,
    accent: ChemAccent,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    ChemCard(
        modifier = modifier.height(ChemAiMetrics.ButtonSecondaryHeight),
        accent = accent,
        onClick = onClick
    ) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(
                text = label,
                style = MaterialTheme.typography.titleSmall,
                color = ChemAiPalette.Ink,
                textAlign = TextAlign.Center
            )
        }
    }
}
