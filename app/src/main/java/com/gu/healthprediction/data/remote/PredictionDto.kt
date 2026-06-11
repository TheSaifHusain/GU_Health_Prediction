package com.gu.healthprediction.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class PredictionRequest(
    val text: String
)

@Serializable
data class PredictionResponseDto(
    val anxiety: CategoryDto? = null,
    val depression: CategoryDto? = null,
    val suicide: CategoryDto? = null,
    val stress: CategoryDto? = null,
    val bipolar: CategoryDto? = null
)

@Serializable
data class CategoryDto(
    val `class`: Int,
    val probabilities: Map<String, Double>
)
