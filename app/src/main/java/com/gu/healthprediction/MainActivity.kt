package com.gu.healthprediction

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.material3.Surface
import androidx.compose.ui.graphics.Color
import com.gu.healthprediction.presentation.prediction.PredictionScreen
import com.gu.healthprediction.presentation.prediction.PredictionViewModel
import com.gu.healthprediction.ui.theme.GUHealthPredictionTheme
import org.koin.androidx.compose.koinViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GUHealthPredictionTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color.Transparent
                ) {
                    val viewModel: PredictionViewModel = koinViewModel()
                    PredictionScreen(viewModel = viewModel)
                }
            }
        }
    }
}
