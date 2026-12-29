package com.chemai.learn

import android.app.Application
import com.chemai.learn.di.AppContainer

class ChemAiApplication : Application() {

    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
