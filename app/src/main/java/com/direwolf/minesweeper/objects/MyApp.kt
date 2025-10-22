package com.direwolf.minesweeper.objects

import android.app.Application
import com.direwolf.minesweeper.data.DataManager

class MyApp : Application() {

    override fun onCreate() {
        super.onCreate()
        DataManager.init(this)
    }
}