package com.innovatrics.dot.samples.thumbautocapture

import com.innovatrics.dot.image.BitmapFactory
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

typealias SdkThumbAutoCaptureResult = com.innovatrics.dot.fingers.thumb.autocapture.ThumbAutoCaptureResult

class CreateUiResultUseCase(
    private val defaultDispatcher: CoroutineDispatcher = Dispatchers.Default,
) {

    suspend operator fun invoke(sdkThumbAutoCaptureResult: SdkThumbAutoCaptureResult): ThumbAutoCaptureResult = withContext(context = defaultDispatcher) {
        ThumbAutoCaptureResult(
            thumbBitmap = sdkThumbAutoCaptureResult.fingerBundle?.let { BitmapFactory.create(image = it.image) },
            thumbAutoCaptureResult = sdkThumbAutoCaptureResult,
        )
    }
}
