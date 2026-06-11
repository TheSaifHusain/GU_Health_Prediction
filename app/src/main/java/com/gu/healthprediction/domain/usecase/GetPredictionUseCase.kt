package com.gu.healthprediction.domain.usecase

import com.gu.healthprediction.domain.model.PredictionResult
import com.gu.healthprediction.domain.repository.PredictionRepository

class GetPredictionUseCase(
    private val repository: PredictionRepository
) {
    suspend operator fun invoke(text: String): PredictionResult? {
        val rawResults = repository.predict(text)
        
        // show only those data who has class 1
        val class1Results = rawResults.filter { it.value.clazz == 1 }
        
        if (class1Results.isEmpty()) return null

        // if multiple class 1 check its probabilities 1 - who has max probabilities 1 show only those
        val bestResult = class1Results.maxByOrNull { it.value.probabilities["1"] ?: 0.0 }
        
        return bestResult?.let { (category, data) ->
            PredictionResult(
                category = category,
                probability = data.probabilities["1"] ?: 0.0
            )
        }
    }
}
