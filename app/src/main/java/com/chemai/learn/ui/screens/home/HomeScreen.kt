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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.chemai.learn.R
import com.chemai.learn.data.prefs.ThemeMode
import com.chemai.learn.ui.components.ChemCard
import com.chemai.learn.ui.components.GradientHero
import com.chemai.learn.ui.components.InfoBanner
import com.chemai.learn.ui.components.SectionHeader
import com.chemai.learn.ui.navigation.ChemDestination
import com.chemai.learn.ui.theme.ChemAccent
import com.chemai.learn.ui.theme.ChemAccents
import com.chemai.learn.ui.theme.ChemAiMetrics
import com.chemai.learn.ui.theme.ChemAiPalette

/**
 * The dashboard. Greets the user, offers quick access to the main sections and
 * provides clearly separated entry points to the offline calculator and the
 * online AI tutor.
 */
@Composable
fun HomeScreen(
    themeMode: ThemeMode,
    onCycleTheme: () -> Unit,
    onOpenTutor: () -> Unit,
    onOpenCalculator: () -> Unit,
    onNavigate: (ChemDestination) -> Unit,
    modifier: Modifier = Modifier
) {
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
