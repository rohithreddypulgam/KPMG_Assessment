package com.example.kpmgassessment

import android.app.Application
import com.example.kpmgassessment.di.AppContainer

class KPMGApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer()
    }
}
