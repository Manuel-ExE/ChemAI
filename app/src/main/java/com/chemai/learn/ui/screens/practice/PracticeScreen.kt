package com.chemai.learn.ui.screens.practice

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
 * Practice section placeholder. Quizzes and timed assessments arrive in a
 * later stage as offline features.
 */
@Composable
fun PracticeScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(Modifier.height(ChemAiMetrics.SpacingSm))
        SectionScaffold(
            title = stringResource(R.string.practice_title),
            subtitle = stringResource(R.string.practice_subtitle)
        ) {
            InfoBanner(
                title = stringResource(R.string.planned_stage),
                body = stringResource(R.string.practice_planned_body)
            )
        }
    }
}
