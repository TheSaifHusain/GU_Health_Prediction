package com.gu.healthprediction.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class PredictionApiClient(private val client: HttpClient) {
    
    suspend fun predict(text: String): PredictionResponseDto {
        return client.post("https://deepaksinghrx-menhel.hf.space/predict") {
            contentType(ContentType.Application.Json)
            setBody(PredictionRequest(text))
        }.body()
    }
}
