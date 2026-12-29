package com.innovatrics.dot.samples.thumbautocapture

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ThumbAutoCaptureViewModel(
    private val createUiResultUseCase: CreateUiResultUseCase,
    private val transformThumbToFingerprint: TransformThumbToFingerprintUseCase,
) : ViewModel() {

    data class State(
        val result: ThumbAutoCaptureResult? = null,
    )

    private val mutableState = MutableStateFlow(State())
    val state = mutableState.asStateFlow()

    private var processingJob: Job? = null

    fun initializeState() {
        processingJob?.cancel()
        mutableState.update { it.copy(result = null) }
    }

    fun process(thumbAutoCaptureResult: com.innovatrics.dot.fingers.thumb.autocapture.ThumbAutoCaptureResult) {
        processingJob = viewModelScope.launch {
            val resultBeforeTransformation = createUiResultUseCase(thumbAutoCaptureResult)
            mutableState.update { it.copy(result = resultBeforeTransformation) }
            val fingerBundle = resultBeforeTransformation.thumbAutoCaptureResult.fingerBundle ?: return@launch
            val fingerprintBitmap = transformThumbToFingerprint(fingerBundle)
            val resultAfterTransformation = resultBeforeTransformation.copy(fingerprintBitmap = fingerprintBitmap)
            mutableState.update { it.copy(result = resultAfterTransformation) }
        }
    }
}
