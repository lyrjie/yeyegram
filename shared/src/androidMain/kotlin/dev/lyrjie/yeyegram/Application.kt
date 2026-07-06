package dev.lyrjie.yeyegram

import android.app.Application
import dev.lyrjie.yeyegram.di.initKoin

class YeyegramApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        initKoin()
    }
}