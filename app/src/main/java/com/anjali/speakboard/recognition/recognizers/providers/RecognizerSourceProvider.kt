package com.anjali.speakboard.recognition.recognizers.providers

import com.anjali.speakboard.data.InstalledModelReference
import com.anjali.speakboard.recognition.recognizers.RecognizerSource

interface RecognizerSourceProvider {
    fun getInstalledModels(): Collection<InstalledModelReference>

    fun recognizerSourceForModel(localModel: InstalledModelReference): RecognizerSource?
}