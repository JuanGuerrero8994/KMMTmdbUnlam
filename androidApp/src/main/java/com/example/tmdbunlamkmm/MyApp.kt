package com.example.tmdbunlamkmm

import android.app.Application
import com.example.tmdbunlamkmm.android.di.*


class MyApp : Application(){
    override fun onCreate() {
        super.onCreate()

        initKoin {
            modules(androidModules)
        }
    }
}