package com.direwolf.minesweeper.activities

import android.content.Intent
import android.os.Bundle
import android.provider.Telephony.Mms.Intents
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.direwolf.minesweeper.R
import com.direwolf.minesweeper.data.Config

class NewGameActivity : TemplateActivity(R.layout.activity_new_game) {
    private lateinit var sizeView: TextView
    private lateinit var difficultyView: TextView
    private lateinit var mistakesView: TextView

    private var sizeIndex = 0
    private var difficultyIndex = 0
    private var mistakesIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        findViewById<Button>(R.id.left_first).setOnClickListener { sizeIndex--; updateViews() }
        findViewById<Button>(R.id.right_first).setOnClickListener { sizeIndex++; updateViews() }
        findViewById<Button>(R.id.left_second).setOnClickListener { difficultyIndex--; updateViews() }
        findViewById<Button>(R.id.right_second).setOnClickListener { difficultyIndex++; updateViews() }
        findViewById<Button>(R.id.left_third).setOnClickListener { mistakesIndex--; updateViews() }
        findViewById<Button>(R.id.right_third).setOnClickListener { mistakesIndex++; updateViews() }

        findViewById<Button>(R.id.backBtn).setOnClickListener { finish() }
        findViewById<Button>(R.id.startBtn).setOnClickListener { startGame() }

        sizeView = findViewById(R.id.size)
        difficultyView = findViewById(R.id.difficulty)
        mistakesView = findViewById(R.id.mistakes)
    }

    private fun updateViews() {
        sizeIndex = (sizeIndex + Config.getSizesSize()) % Config.getSizesSize()
        difficultyIndex = (difficultyIndex + Config.getDifficultySize()) % Config.getDifficultySize()
        mistakesIndex = (mistakesIndex + Config.getMistakesSize()) % Config.getMistakesSize()
        sizeView.text = "${Config.getSizesName(sizeIndex).first}x${Config.getSizesName(sizeIndex).second}"
        difficultyView.text = Config.getDifficultyName(difficultyIndex).uppercase()
        mistakesView.text =
            if (Config.getMistakesName(mistakesIndex) == 0) "Infinity"
            else Config.getMistakesName(mistakesIndex).toString()
    }

    private fun startGame() {
        val intent = Intent(this, GameActivity::class.java)
        intent.putExtra("difficulty", difficultyIndex)
        intent.putExtra("size", sizeIndex)
        intent.putExtra("mistakes", mistakesIndex)
        startActivity(intent)
        finish()
    }
}