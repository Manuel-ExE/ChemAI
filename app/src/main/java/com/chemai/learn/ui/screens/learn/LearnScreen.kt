package com.chemai.learn.ui.screens.learn

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.chemai.learn.R
import com.chemai.learn.ui.components.InfoBanner
import com.chemai.learn.ui.components.SectionScaffold
import com.chemai.learn.ui.theme.ChemAiMetrics

/**
 * Learn section placeholder. Structured notes, topics and prerequisite paths
 * are migrated in a later stage; nothing here pretends to be finished content.
 */
@Composable
fun LearnScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(Modifier.height(ChemAiMetrics.SpacingSm))
        SectionScaffold(
            title = stringResource(R.string.learn_title),
            subtitle = stringResource(R.string.learn_subtitle)
        ) {
            InfoBanner(
                title = stringResource(R.string.planned_stage),
                body = stringResource(R.string.learn_planned_body)
            )
        }
    }
}
