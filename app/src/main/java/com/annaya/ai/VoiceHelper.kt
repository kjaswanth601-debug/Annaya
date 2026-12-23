package com.annaya.ai

import android.app.Activity
import android.content.Intent
import android.speech.RecognizerIntent
import android.speech.tts.TextToSpeech
import java.util.Locale

class VoiceHelper(
    private val activity: Activity,
    private val requestCode: Int = REQUEST_CODE_SPEECH
) {
    private var tts: TextToSpeech? = null
    private var ttsReady = false

    init {
        tts = TextToSpeech(activity) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val locale = Locale.getDefault()
                val result = tts?.setLanguage(locale)
                ttsReady = result != TextToSpeech.LANG_MISSING_DATA &&
                    result != TextToSpeech.LANG_NOT_SUPPORTED
                if (!ttsReady) {
                    tts?.language = Locale.US
                    ttsReady = true
                }
            }
        }
    }

    fun startListening(languageTag: String? = null) {
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(
                RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
            )
            val targetLocale = languageTag?.let { Locale.forLanguageTag(it) } ?: Locale.getDefault()
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, targetLocale)
            putExtra(RecognizerIntent.EXTRA_PROMPT, "Speak to ANNAYA")
        }
        activity.startActivityForResult(intent, requestCode)
    }

    fun speak(text: String, languageTag: String? = null) {
        if (text.isBlank()) return
        val engine = tts ?: return
        if (languageTag != null) {
            val locale = Locale.forLanguageTag(languageTag)
            val status = engine.setLanguage(locale)
            if (status == TextToSpeech.LANG_MISSING_DATA || status == TextToSpeech.LANG_NOT_SUPPORTED) {
                engine.language = Locale.getDefault()
            }
        }
        engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "annaya_reply")
    }

    fun stopSpeaking() {
        tts?.stop()
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
        ttsReady = false
    }

    companion object {
        const val REQUEST_CODE_SPEECH = 1001

        fun extractSpokenText(data: Intent?): String? {
            val matches = data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            return matches?.firstOrNull()?.takeIf { it.isNotBlank() }
        }
    }
}
