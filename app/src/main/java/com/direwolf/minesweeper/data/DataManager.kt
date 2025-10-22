package com.direwolf.minesweeper.data

import android.content.Context
import android.content.SharedPreferences

object DataManager {

    private lateinit var prefs: SharedPreferences

    fun init(context: Context) {
        prefs = context.applicationContext.getSharedPreferences("mineSweeper_data", Context.MODE_PRIVATE)
    }
}