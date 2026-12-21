package com.example.ui.viewmodel

import android.graphics.Bitmap
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.data.ai.TryOnGenerator
import com.example.data.ai.TryOnMode
import com.example.data.ai.TryOnTarget
import com.example.data.ai.VirtualTryOnService
import com.example.data.model.StyleProfile
import com.google.firebase.ai.type.QuotaExceededException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout

sealed interface TryOnRenderState {
    data object Idle : TryOnRenderState
    data object Loading : TryOnRenderState
    data class Success(
        val bitmap: Bitmap,
        val targetTitle: String,
        val mode: TryOnMode
    ) : TryOnRenderState
    data class Error(val message: String) : TryOnRenderState
}

data class VirtualTryOnSessionState(
    val isSheetOpen: Boolean = false,
    val target: TryOnTarget? = null,
    val mode: TryOnMode = TryOnMode.STUDIO_MODEL,
    val userPhoto: Bitmap? = null,
    val garmentReferencePhoto: Bitmap? = null,
    val customTweakNote: String = "",
    val renderState: TryOnRenderState = TryOnRenderState.Idle,
    val isSavingToGallery: Boolean = false,
    val savedCurrentRender: Boolean = false
) {
    val canGenerate: Boolean
        get() = target != null &&
            renderState !is TryOnRenderState.Loading &&
            (mode == TryOnMode.STUDIO_MODEL || userPhoto != null)
}

class VirtualTryOnViewModel(
    private val generator: TryOnGenerator = VirtualTryOnService()
) : ViewModel() {

    private val _uiState = MutableStateFlow(VirtualTryOnSessionState())
    val uiState: StateFlow<VirtualTryOnSessionState> = _uiState.asStateFlow()

    private var activeJob: Job? = null

    fun openTryOn(target: TryOnTarget) {
        activeJob?.cancel()
        _uiState.update { current ->
            current.copy(
                isSheetOpen = true,
                target = target,
                renderState = TryOnRenderState.Idle,
                isSavingToGallery = false,
                savedCurrentRender = false
            )
        }
    }

    fun closeTryOn() {
        activeJob?.cancel()
        _uiState.update { it.copy(isSheetOpen = false) }
    }

    fun setMode(mode: TryOnMode) {
        _uiState.update { current ->
            if (current.mode == mode) current else current.copy(
                mode = mode,
                renderState = TryOnRenderState.Idle,
                isSavingToGallery = false,
                savedCurrentRender = false
            )
        }
    }

    fun setUserPhoto(bitmap: Bitmap?) {
        _uiState.update {
            it.copy(
                userPhoto = bitmap,
                renderState = TryOnRenderState.Idle,
                isSavingToGallery = false,
                savedCurrentRender = false
            )
        }
    }

    fun setGarmentReferencePhoto(bitmap: Bitmap?) {
        _uiState.update {
            it.copy(
                garmentReferencePhoto = bitmap,
                renderState = TryOnRenderState.Idle,
                isSavingToGallery = false,
                savedCurrentRender = false
            )
        }
    }

    fun setCustomTweakNote(note: String) {
        _uiState.update { it.copy(customTweakNote = note) }
    }

    fun applyQuickTweak(tweak: String) {
        _uiState.update { current ->
            val trimmed = current.customTweakNote.trim()
            val nextNote = when {
                trimmed.isEmpty() -> tweak
                trimmed.contains(tweak, ignoreCase = true) -> trimmed
                else -> "$trimmed. $tweak"
            }
            current.copy(customTweakNote = nextNote)
        }
    }

    fun cancelGeneration() {
        activeJob?.cancel()
        _uiState.update { current ->
            if (current.renderState is TryOnRenderState.Loading) {
                current.copy(renderState = TryOnRenderState.Idle)
            } else {
                current
            }
        }
    }

    fun generate(profile: StyleProfile?) {
        val snapshot = _uiState.value
        val target = snapshot.target ?: return
        if (snapshot.mode == TryOnMode.MY_PHOTO && snapshot.userPhoto == null) {
            _uiState.update {
                it.copy(
                    renderState = TryOnRenderState.Error(
                        "Please select a photo first, or switch to Studio Preview mode."
                    )
                )
            }
            return
        }

        activeJob?.cancel()
        activeJob = viewModelScope.launch {
            _uiState.update {
                it.copy(
                    renderState = TryOnRenderState.Loading,
                    isSavingToGallery = false,
                    savedCurrentRender = false
                )
            }
            try {
                // Realistic 60-second budget for image synthesis
                val renderedBitmap = withTimeout(TRY_ON_TIMEOUT_MS) {
                    generator.generateTryOn(
                        target = target,
                        mode = snapshot.mode,
                        userPhoto = snapshot.userPhoto,
                        garmentReferencePhoto = snapshot.garmentReferencePhoto,
                        profile = profile,
                        customTweakNote = snapshot.customTweakNote
                    )
                }
                _uiState.update {
                    it.copy(
                        renderState = TryOnRenderState.Success(
                            bitmap = renderedBitmap,
                            targetTitle = target.title,
                            mode = snapshot.mode
                        )
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Virtual try-on timed out after ${TRY_ON_TIMEOUT_MS}ms", e)
                _uiState.update {
                    it.copy(
                        renderState = TryOnRenderState.Error(
                            "Virtual try-on timed out after 60 seconds. Please retry with a clearer photo or shorter styling note."
                        )
                    )
                }
            } catch (e: QuotaExceededException) {
                Log.e(TAG, "Virtual try-on quota exceeded", e)
                _uiState.update {
                    it.copy(
                        renderState = TryOnRenderState.Error(
                            "Image generation quota exceeded. Please try again later or verify your Firebase Blaze plan quota."
                        )
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Virtual try-on failed", e)
                val raw = e.localizedMessage?.takeIf { it.isNotBlank() } ?: "Virtual try-on failed."
                _uiState.update {
                    it.copy(
                        renderState = TryOnRenderState.Error(raw)
                    )
                }
            }
        }
    }

    fun setSavingToGallery(saving: Boolean) {
        _uiState.update { it.copy(isSavingToGallery = saving) }
    }

    fun markCurrentRenderSaved() {
        _uiState.update { it.copy(isSavingToGallery = false, savedCurrentRender = true) }
    }

    fun resetResult() {
        activeJob?.cancel()
        _uiState.update {
            it.copy(
                renderState = TryOnRenderState.Idle,
                isSavingToGallery = false,
                savedCurrentRender = false
            )
        }
    }

    companion object {
        private const val TAG = "VirtualTryOnVM"
        private const val TRY_ON_TIMEOUT_MS = 60_000L

        fun provideFactory(
            generator: TryOnGenerator = VirtualTryOnService()
        ): ViewModelProvider.Factory = viewModelFactory {
            initializer { VirtualTryOnViewModel(generator) }
        }
    }
}
