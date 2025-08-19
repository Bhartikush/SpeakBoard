package com.anjali.speakboard.recognition.recognizers.providers

import com.anjali.speakboard.data.InstalledModelReference
import com.anjali.speakboard.recognition.recognizers.RecognizerSource

class VoskServerProvider : RecognizerSourceProvider {
    override fun getInstalledModels(): List<InstalledModelReference> {
        TODO("Not yet implemented")
    }

    override fun recognizerSourceForModel(localModel: InstalledModelReference): RecognizerSource? {
        TODO("Not yet implemented")
    }
}