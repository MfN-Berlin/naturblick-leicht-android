/*
 * Copyright © 2026 Museum für Naturkunde Berlin.
 * This code is licensed under MIT license (see LICENSE.txt for details)
 */

package berlin.mfn.naturblick.leicht.viewmodel

import android.app.Application
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.TextToSpeech.LANG_AVAILABLE
import android.speech.tts.TextToSpeech.LANG_COUNTRY_AVAILABLE
import android.speech.tts.TextToSpeech.LANG_COUNTRY_VAR_AVAILABLE
import android.speech.tts.TextToSpeech.QUEUE_ADD
import android.speech.tts.UtteranceProgressListener
import androidx.lifecycle.AndroidViewModel

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import java.util.Locale

class TTSViewModel(app: Application) : AndroidViewModel(app), TextToSpeech.OnInitListener {
    private val tts = TextToSpeech(app, this)
    val available = MutableStateFlow(false)
    val isPlaying = MutableStateFlow(false)

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val langAvailability = tts.isLanguageAvailable(Locale.GERMAN)
            if (langAvailability == LANG_AVAILABLE || langAvailability == LANG_COUNTRY_AVAILABLE || langAvailability == LANG_COUNTRY_VAR_AVAILABLE) {
                tts.language = Locale.GERMAN
                tts.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onDone(utteranceId: String?) {
                        isPlaying.update { false }
                    }

                    override fun onError(utteranceId: String?) {
                        isPlaying.update { false }
                    }

                    override fun onError(utteranceId: String?, errorCode: Int) {
                        isPlaying.update { false }
                    }

                    override fun onStop(utteranceId: String?, interrupted: Boolean) {
                        isPlaying.update { false }
                    }

                    override fun onStart(utteranceId: String?) {
                        isPlaying.update { true }
                    }
                })
                available.update { true }
            }
        }
    }

    fun stop() {
        tts.stop()
    }

    fun speak(text: String) {
        tts.speak(text, QUEUE_ADD, Bundle.EMPTY, "id")
    }

    override fun onCleared() {
        tts.shutdown()
    }

}