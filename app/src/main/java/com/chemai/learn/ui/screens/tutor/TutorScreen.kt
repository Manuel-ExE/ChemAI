package com.chemai.learn.ui.screens.tutor

import android.content.Context
import android.graphics.BitmapFactory
import android.net.Uri
import android.util.Base64
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chemai.learn.R
import com.chemai.learn.data.ai.ChemAiAttachment
import com.chemai.learn.ui.AppViewModelProvider
import com.chemai.learn.ui.theme.ChemAiMetrics
import com.chemai.learn.ui.theme.ChemAiPalette

/**
 * The online AI tutor — the app's only feature that talks to the network.
 * It preserves the existing ChemAI Cloudflare Worker contract:
 *  - text tutoring          (mode = "chat", no attachment)
 *  - image analysis         (mode = "chat" + attachment → vision model)
 *  - image generation       (mode = "image")
 *
 * Everything else in ChemAI works fully offline.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TutorScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: TutorViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val listState = rememberLazyListState()

    val pickImage = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            readImageAsAttachment(context, uri)?.let(viewModel::attachImage)
        }
    }

    LaunchedEffect(state.messages.size) {
        if (state.messages.isNotEmpty()) listState.animateScrollToItem(state.messages.lastIndex)
    }

    Column(modifier = modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text(stringResource(R.string.tutor_title)) },
            navigationIcon = {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.back)
                    )
                }
            }
        )

        Text(
            text = stringResource(R.string.tutor_online_notice),
            style = MaterialTheme.typography.bodySmall,
            color = ChemAiPalette.InkMuted,
            modifier = Modifier.padding(
                horizontal = ChemAiMetrics.ScreenGutter,
                vertical = ChemAiMetrics.SpacingSm
            )
        )

        if (state.messages.isEmpty()) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(ChemAiMetrics.ScreenGutter),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.tutor_empty),
                    style = MaterialTheme.typography.bodyLarge,
                    color = ChemAiPalette.InkMuted,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(
                    horizontal = ChemAiMetrics.ScreenGutter,
                    vertical = ChemAiMetrics.SpacingSm
                ),
                verticalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingSm)
            ) {
                items(state.messages) { message -> MessageBubble(message) }
            }
        }

        state.error?.let { error ->
            Text(
                text = error,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(
                    horizontal = ChemAiMetrics.ScreenGutter,
                    vertical = ChemAiMetrics.SpacingXs
                )
            )
        }

        state.attachment?.let { attachment ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = ChemAiMetrics.ScreenGutter,
                        vertical = ChemAiMetrics.SpacingXs
                    ),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingSm)
            ) {
                Text(
                    text = stringResource(R.string.tutor_attachment_ready, attachment.name),
                    style = MaterialTheme.typography.bodySmall,
                    color = ChemAiPalette.InkMuted,
                    modifier = Modifier.weight(1f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                IconButton(onClick = viewModel::clearAttachment) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = stringResource(R.string.tutor_remove_attachment)
                    )
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = ChemAiMetrics.SpacingSm,
                    vertical = ChemAiMetrics.SpacingSm
                ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(ChemAiMetrics.SpacingXs)
        ) {
            IconButton(onClick = { pickImage.launch("image/*") }, enabled = !state.isSending) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = stringResource(R.string.tutor_attach)
                )
            }
            OutlinedTextField(
                value = state.input,
                onValueChange = viewModel::onInputChange,
                modifier = Modifier.weight(1f),
                placeholder = { Text(stringResource(R.string.tutor_hint)) },
                maxLines = 4,
                enabled = !state.isSending
            )
            IconButton(onClick = viewModel::send, enabled = state.canSend) {
                if (state.isSending) {
                    CircularProgressIndicator(modifier = Modifier.size(24.dp), strokeWidth = 2.dp)
                } else {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Send,
                        contentDescription = stringResource(R.string.tutor_send)
                    )
                }
            }
        }

        TextButton(
            onClick = viewModel::generateImage,
            enabled = state.input.isNotBlank() && !state.isSending,
            modifier = Modifier
                .align(Alignment.End)
                .padding(horizontal = ChemAiMetrics.ScreenGutter)
        ) {
            Text(stringResource(R.string.tutor_generate_image))
        }

        Spacer(Modifier.height(ChemAiMetrics.SpacingSm))
    }
}

@Composable
private fun MessageBubble(message: TutorMessage) {
    val bubbleColor = if (message.fromUser) {
        ChemAiPalette.MintSoft
    } else {
        MaterialTheme.colorScheme.surfaceContainerHigh
    }
    val horizontal = if (message.fromUser) Alignment.End else Alignment.Start

    Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = horizontal) {
        Surface(shape = MaterialTheme.shapes.large, color = bubbleColor) {
            Column(modifier = Modifier.padding(ChemAiMetrics.SpacingMd)) {
                message.imageDataUrl?.let { dataUrl ->
                    val bitmap = remember(dataUrl) { decodeDataUrl(dataUrl) }
                    if (bitmap != null) {
                        Image(
                            bitmap = bitmap,
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(max = 260.dp)
                                .clip(MaterialTheme.shapes.medium)
                        )
                        Spacer(Modifier.height(ChemAiMetrics.SpacingSm))
                    }
                }
                Text(
                    text = message.text,
                    style = MaterialTheme.typography.bodyMedium,
                    color = ChemAiPalette.Ink
                )
            }
        }
    }
}

/** Reads a picked image into the Worker's expected attachment shape. */
private fun readImageAsAttachment(context: Context, uri: Uri): ChemAiAttachment? {
    val mime = (context.contentResolver.getType(uri) ?: "image/jpeg").lowercase()
    val supported = setOf("image/jpeg", "image/jpg", "image/png", "image/webp")
    if (mime !in supported) return null

    val bytes = context.contentResolver.openInputStream(uri)?.use { it.readBytes() } ?: return null
    val base64 = Base64.encodeToString(bytes, Base64.NO_WRAP)
    return ChemAiAttachment(
        name = uri.lastPathSegment ?: "attachment",
        mime = mime,
        dataUrl = "data:$mime;base64,$base64"
    )
}

/** Decodes a "data:image/...;base64," URL (e.g. a generated image) to a bitmap. */
private fun decodeDataUrl(dataUrl: String): ImageBitmap? {
    val comma = dataUrl.indexOf(',')
    if (comma <= 0) return null
    val bytes = runCatching {
        Base64.decode(dataUrl.substring(comma + 1), Base64.DEFAULT)
    }.getOrNull() ?: return null
    val bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.size) ?: return null
    return bitmap.asImageBitmap()
}
