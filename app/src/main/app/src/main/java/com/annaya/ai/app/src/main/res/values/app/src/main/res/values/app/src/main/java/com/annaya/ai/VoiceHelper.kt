
package com.annaya.ai

import android.app.Activity
import android.content.Intent
import android.speech.RecognizerIntent
import java.util.Locale

class VoiceHelper(private val activity: Activity) {

    fun startListening() {
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)

        intent.putExtra(
            RecognizerIntent.EXTRA_LANGUAGE_MODEL,
            RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
        )

        intent.putExtra(
            RecognizerIntent.EXTRA_LANGUAGE,
            Locale.getDefault()
        )

        intent.putExtra(
            RecognizerIntent.EXTRA_PROMPT,
            "Speak to ANNAYA"
        )

        activity.startActivityForResult(intent, 1001)
    }
}
