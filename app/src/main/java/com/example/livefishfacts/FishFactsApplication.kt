// Marshal Wahl
package com.example.livefishfacts

import android.app.Application
import com.example.livefishfacts.data.AppContainer
import com.example.livefishfacts.data.DefaultAppContainer

class FishFactsApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
    }
}