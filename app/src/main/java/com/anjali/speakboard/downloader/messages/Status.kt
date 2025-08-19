package com.anjali.speakboard.downloader.messages

import java.util.*

data class Status(
    val current: ModelInfo?,
    val queued: Queue<ModelInfo>,
    val downloadProgress: Float,
    val unzipProgress: Float,
    val state: State
)