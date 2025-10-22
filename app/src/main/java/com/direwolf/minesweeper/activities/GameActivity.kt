package com.direwolf.minesweeper.activities

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import com.direwolf.minesweeper.R
import com.direwolf.minesweeper.data.Config
import com.direwolf.minesweeper.data.DataManager
import com.direwolf.minesweeper.data.Game
import com.direwolf.minesweeper.objects.FieldView

class GameActivity : TemplateActivity(R.layout.activity_game) {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val difficultyIndex = intent.getIntExtra("difficulty", 0);
        val sizeIndex = intent.getIntExtra("size", 0);
        val mistakesIndex = intent.getIntExtra("mistakes", 0);

        val size = Config.getSizesName(sizeIndex)
        val mistakes = Config.getMistakesName(mistakesIndex)

        val game = Game(difficultyIndex, mistakes, size, findViewById(R.id.mistakes), findViewById(R.id.bombs), this)
        val fieldView = findViewById<FieldView>(R.id.fieldView)
        fieldView.initializeField(game.field)
        findViewById<Button>(R.id.backBtn).setOnClickListener { finish() }
        game.updateUI()
    }
}