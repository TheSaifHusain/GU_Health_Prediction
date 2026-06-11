package com.gu.healthprediction.domain.repository

import com.gu.healthprediction.domain.model.PredictionResult

interface PredictionRepository {
    suspend fun predict(text: String): Map<String, PredictionData>
}

data class PredictionData(
    val clazz: Int,
    val probabilities: Map<String, Double>
)
