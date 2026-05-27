package com.raithavarta.models

data class AiRequest(
    val cropType: String,
    val question: String,
    val imageUri: String? = null
)
