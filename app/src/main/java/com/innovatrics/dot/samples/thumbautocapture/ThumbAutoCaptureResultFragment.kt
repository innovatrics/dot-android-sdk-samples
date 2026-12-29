package com.innovatrics.dot.samples.thumbautocapture

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.google.android.material.progressindicator.CircularProgressIndicator
import com.innovatrics.dot.samples.R
import com.innovatrics.dot.samples.ui.gson
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class ThumbAutoCaptureResultFragment : Fragment(R.layout.fragment_thumb_auto_capture_result) {

    private val thumbAutoCaptureViewModel: ThumbAutoCaptureViewModel by activityViewModels()

    private lateinit var thumbImageView: ImageView
    private lateinit var fingerprintImageProgressIndicator: CircularProgressIndicator
    private lateinit var fingerprintImageView: ImageView
    private lateinit var textView: TextView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setViews(view)
        setupThumbAutoCaptureViewModel()
    }

    private fun setViews(view: View) {
        thumbImageView = view.findViewById(R.id.thumb_image)
        fingerprintImageProgressIndicator = view.findViewById(R.id.fingerprint_image_progress_indicator)
        fingerprintImageView = view.findViewById(R.id.fingerprint_image)
        textView = view.findViewById(R.id.text)
    }

    private fun setupThumbAutoCaptureViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(state = Lifecycle.State.STARTED) {
                thumbAutoCaptureViewModel.state.collectLatest { state ->
                    showResult(result = state.result!!)
                }
            }
        }
    }

    private fun showResult(result: ThumbAutoCaptureResult) {
        thumbImageView.setImageBitmap(result.thumbBitmap)
        showFingerprint(result)
        textView.text = gson.toJson(result)
    }

    private fun showFingerprint(result: ThumbAutoCaptureResult) {
        if (result.thumbBitmap != null && result.fingerprintBitmap == null) {
            fingerprintImageProgressIndicator.visibility = View.VISIBLE
        } else {
            fingerprintImageProgressIndicator.visibility = View.GONE
        }
        fingerprintImageView.setImageBitmap(result.fingerprintBitmap)
    }
}
