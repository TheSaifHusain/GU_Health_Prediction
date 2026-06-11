package com.gu.healthprediction

import android.app.Application
import com.gu.healthprediction.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class HealthPredictionApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@HealthPredictionApp)
            modules(appModule)
        }
    }
}
