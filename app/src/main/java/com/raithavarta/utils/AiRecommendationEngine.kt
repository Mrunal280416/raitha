package com.raithavarta.utils

import com.raithavarta.models.AiResponse

class AiRecommendationEngine {
    fun summarizeAdvisory(longText: String): String {
        val cleaned = longText
            .replace("Apply", "Use", ignoreCase = true)
            .replace("to control", "to stop", ignoreCase = true)
            .trim()
        return cleaned.split(".").firstOrNull().orEmpty().take(120).ifBlank {
            "Check crop condition today and take advice from the nearest agriculture officer."
        }
    }

    fun answerQuestion(cropType: String, question: String): AiResponse {
        val normalized = question.lowercase()
        val pestAdvice = when {
            "aphid" in normalized || "pest" in normalized -> "Spray neem pesticide every 10 days to stop aphids and sucking pests."
            "fung" in normalized || "spot" in normalized || "disease" in normalized -> "Remove infected leaves, keep spacing, and use officer-approved fungicide."
            else -> "Inspect leaves, stem, and soil moisture before selecting any pesticide."
        }
        val cropAction = when (cropType) {
            "Paddy" -> "Maintain shallow water and avoid excess urea."
            "Coconut" -> "Mulch the basin and check the crown for beetle damage."
            "Tomato" -> "Water near the root and remove lower diseased leaves."
            "Areca Nut" -> "Keep drainage open and avoid water stagnation."
            "Cotton" -> "Use sticky traps and monitor the underside of leaves."
            "Maize" -> "Check whorls for larvae and act early."
            else -> "Choose the crop, inspect the plant, and follow local weather advice."
        }
        return AiResponse(
            summary = summarizeAdvisory(question),
            action = cropAction,
            pestControl = pestAdvice
        )
    }
}
