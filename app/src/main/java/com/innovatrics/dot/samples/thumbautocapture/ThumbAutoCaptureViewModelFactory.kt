package com.innovatrics.dot.samples.thumbautocapture

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class ThumbAutoCaptureViewModelFactory : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return ThumbAutoCaptureViewModel(
            createUiResultUseCase = CreateUiResultUseCase(),
            transformThumbToFingerprint = TransformThumbToFingerprintUseCase(),
        ) as T
    }
}
