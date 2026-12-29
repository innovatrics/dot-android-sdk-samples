package com.innovatrics.dot.samples.thumbautocapture

import android.graphics.Bitmap
import com.innovatrics.dot.fingers.autocapture.FingerBundle
import com.innovatrics.dot.fingers.transformation.FingerToFingerprintTransformer
import com.innovatrics.dot.fingers.transformation.FingerToFingerprintTransformerFactory
import com.innovatrics.dot.samples.image.toBitmap
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TransformThumbToFingerprintUseCase(
    private val defaultDispatcher: CoroutineDispatcher = Dispatchers.Default,
) {

    private val fingerToFingerprintTransformer: FingerToFingerprintTransformer by lazy { FingerToFingerprintTransformerFactory.create() }

    suspend operator fun invoke(fingerBundle: FingerBundle): Bitmap = withContext(context = defaultDispatcher) {
        fingerToFingerprintTransformer.transform(fingerBundle).toBitmap()
    }
}
