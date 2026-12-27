package com.chemai.learn.ui.screens.tutor

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.chemai.learn.data.ai.ChemAiAttachment
import com.chemai.learn.data.ai.ChemAiChatRequest
import com.chemai.learn.data.ai.ChemAiClient
import com.chemai.learn.data.ai.ChemAiHistoryItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/** A single entry in the tutor conversation. */
data class TutorMessage(
    val fromUser: Boolean,
    val text: String,
    val imageDataUrl: String? = null
)

data class TutorUiState(
    val input: String = "",
    val messages: List<TutorMessage> = emptyList(),
    val attachment: ChemAiAttachment? = null,
    val isSending: Boolean = false,
    val error: String? = null
) {
    val canSend: Boolean get() = (input.isNotBlank() || attachment != null) && !isSending
}

/**
 * Drives the AI tutor. This screen is the ONLY online feature and is kept
 * deliberately separate from the offline learning features (notes, balance,
 * practice). It talks to the preserved ChemAI Cloudflare Worker through
 * [ChemAiClient] — text tutoring, image analysis (vision) and image generation
 * (mode = "image") all use the existing request/response contract unchanged.
 */
class TutorViewModel(
    private val client: ChemAiClient
) : ViewModel() {

    private val _state = MutableStateFlow(TutorUiState())
    val state: StateFlow<TutorUiState> = _state.asStateFlow()

    fun onInputChange(value: String) = _state.update { it.copy(input = value) }

    fun attachImage(attachment: ChemAiAttachment) =
        _state.update { it.copy(attachment = attachment, error = null) }

    fun clearAttachment() = _state.update { it.copy(attachment = null) }

    /** Sends the current input (and attachment, if any) as a chat / vision request. */
    fun send() {
        val current = _state.value
        if (!current.canSend) return

        val message = current.input.trim()
        val attachment = current.attachment
        val history = current.messages.map {
            ChemAiHistoryItem(
                role = if (it.fromUser) "user" else "assistant",
                content = it.text
            )
        }

        _state.update {
            it.copy(
                messages = it.messages + TutorMessage(
                    fromUser = true,
                    text = message.ifBlank { "Analyse the attached image." },
                    imageDataUrl = attachment?.dataUrl
                ),
                input = "",
                attachment = null,
                isSending = true,
                error = null
            )
        }

        viewModelScope.launch {
            val result = client.ask(
                ChemAiChatRequest(
                    message = message,
                    mode = ChemAiChatRequest.MODE_CHAT,
                    history = history,
                    attachment = attachment
                )
            )
            result
                .onSuccess { response ->
                    val text = response.text
                    when {
                        response.imageDataUrl != null -> _state.update {
                            it.copy(
                                messages = it.messages + TutorMessage(
                                    fromUser = false,
                                    text = response.text ?: "Generated image",
                                    imageDataUrl = response.imageDataUrl
                                ),
                                isSending = false
                            )
                        }
                        response.isError -> _state.update {
                            it.copy(isSending = false, error = response.error)
                        }
                        text.isNullOrBlank() -> _state.update {
                            it.copy(isSending = false, error = "The tutor returned an empty answer.")
                        }
                        else -> _state.update {
                            it.copy(
                                messages = it.messages + TutorMessage(fromUser = false, text = text),
                                isSending = false
                            )
                        }
                    }
                }
                .onFailure { e ->
                    _state.update {
                        it.copy(
                            isSending = false,
                            error = e.message ?: "Request failed. Check your connection."
                        )
                    }
                }
        }
    }

    /** Requests an image from the Worker (mode = "image"). Text prompt only. */
    fun generateImage() {
        val prompt = _state.value.input.trim()
        if (prompt.isBlank() || _state.value.isSending) return

        _state.update {
            it.copy(
                messages = it.messages + TutorMessage(fromUser = true, text = "Generate image: $prompt"),
                input = "",
                attachment = null,
                isSending = true,
                error = null
            )
        }

        viewModelScope.launch {
            val result = client.ask(
                ChemAiChatRequest(message = prompt, mode = ChemAiChatRequest.MODE_IMAGE)
            )
            result
                .onSuccess { response ->
                    val generated = response.imageDataUrl
                    if (generated != null) {
                        _state.update {
                            it.copy(
                                messages = it.messages + TutorMessage(
                                    fromUser = false,
                                    text = response.text ?: "Generated image",
                                    imageDataUrl = generated
                                ),
                                isSending = false
                            )
                        }
                    } else {
                        _state.update {
                            it.copy(
                                isSending = false,
                                error = response.error ?: "Image generation returned no image."
                            )
                        }
                    }
                }
                .onFailure { e ->
                    _state.update {
                        it.copy(
                            isSending = false,
                            error = e.message ?: "Request failed. Check your connection."
                        )
                    }
                }
        }
    }
}
