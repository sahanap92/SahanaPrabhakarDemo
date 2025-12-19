package com.example.sahanaprabhakardemo

import android.app.Application
import com.example.sahanaprabhakardemo.di.frameWorkModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class HoldingsApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@HoldingsApplication)
            modules(frameWorkModule)
        }
    }

}
