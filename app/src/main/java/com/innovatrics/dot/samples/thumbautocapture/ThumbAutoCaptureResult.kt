package com.innovatrics.dot.samples.thumbautocapture

import android.graphics.Bitmap

data class ThumbAutoCaptureResult(
    val thumbBitmap: Bitmap?,
    val fingerprintBitmap: Bitmap? = null,
    val thumbAutoCaptureResult: com.innovatrics.dot.fingers.thumb.autocapture.ThumbAutoCaptureResult,
)
