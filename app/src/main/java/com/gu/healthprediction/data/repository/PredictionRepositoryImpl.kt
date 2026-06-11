package com.gu.healthprediction.data.repository

import com.gu.healthprediction.data.remote.PredictionApiClient
import com.gu.healthprediction.domain.repository.PredictionData
import com.gu.healthprediction.domain.repository.PredictionRepository

class PredictionRepositoryImpl(
    private val apiClient: PredictionApiClient
) : PredictionRepository {
    
    override suspend fun predict(text: String): Map<String, PredictionData> {
        val response = apiClient.predict(text)
        
        return buildMap {
            response.anxiety?.let { put("Anxiety", PredictionData(it.`class`, it.probabilities)) }
            response.depression?.let { put("Depression", PredictionData(it.`class`, it.probabilities)) }
            response.suicide?.let { put("Suicide", PredictionData(it.`class`, it.probabilities)) }
            response.stress?.let { put("Stress", PredictionData(it.`class`, it.probabilities)) }
            response.bipolar?.let { put("Bipolar", PredictionData(it.`class`, it.probabilities)) }
        }
    }
}
