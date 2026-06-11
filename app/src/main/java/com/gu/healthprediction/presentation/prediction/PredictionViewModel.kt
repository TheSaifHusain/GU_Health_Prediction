package com.gu.healthprediction.presentation.prediction

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gu.healthprediction.domain.usecase.GetPredictionUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PredictionViewModel(
    private val getPredictionUseCase: GetPredictionUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(PredictionState())
    val state = _state.asStateFlow()

    fun onEvent(event: PredictionEvent) {
        when (event) {
            is PredictionEvent.OnTextChange -> {
                _state.update { it.copy(inputText = event.text) }
            }
            PredictionEvent.OnPredictClick -> {
                predict()
            }
        }
    }

    private fun predict() {
        val text = _state.value.inputText
        if (text.isBlank()) return

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, hasError = false, result = null, noIssueDetected = false) }
            try {
                val result = getPredictionUseCase(text)
                _state.update { 
                    it.copy(
                        isLoading = false, 
                        result = result,
                        noIssueDetected = result == null
                    ) 
                }
            } catch (e: Exception) {
                _state.update { it.copy(isLoading = false, hasError = true) }
            }
        }
    }
}
