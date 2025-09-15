package com.example.tmdbunlamkmm

import android.app.Application
import com.example.tmdbunlamkmm.android.di.androidModule
import com.example.tmdbunlamkmm.di.initKoin


class MyApp : Application(){
    override fun onCreate() {
        super.onCreate()

        initKoin {
            modules(androidModule)
        }
    }
}