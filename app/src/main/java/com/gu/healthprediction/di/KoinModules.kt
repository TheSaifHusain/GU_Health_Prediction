package com.gu.healthprediction.di

import com.gu.healthprediction.data.remote.PredictionApiClient
import com.gu.healthprediction.data.repository.PredictionRepositoryImpl
import com.gu.healthprediction.domain.repository.PredictionRepository
import com.gu.healthprediction.domain.usecase.GetPredictionUseCase
import com.gu.healthprediction.presentation.prediction.PredictionViewModel
import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module
import org.koin.core.module.dsl.viewModelOf

val appModule = module {
    single {
        HttpClient(CIO) {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    isLenient = true
                })
            }
        }
    }
    
    singleOf(::PredictionApiClient)
    singleOf(::PredictionRepositoryImpl) bind PredictionRepository::class
    factoryOf(::GetPredictionUseCase)
    viewModelOf(::PredictionViewModel)
}
