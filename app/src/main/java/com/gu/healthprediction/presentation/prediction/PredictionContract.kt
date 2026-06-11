package com.gu.healthprediction.presentation.prediction

import com.gu.healthprediction.domain.model.PredictionResult

data class PredictionState(
    val inputText: String = "",
    val isLoading: Boolean = false,
    val result: PredictionResult? = null,
    val hasError: Boolean = false,
    val noIssueDetected: Boolean = false
)

sealed interface PredictionEvent {
    data class OnTextChange(val text: String) : PredictionEvent
    data object OnPredictClick : PredictionEvent
}
