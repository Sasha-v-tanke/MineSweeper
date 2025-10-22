package com.direwolf.minesweeper.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.direwolf.minesweeper.R
import com.direwolf.minesweeper.ui.theme.MineSweeperTheme

class MainActivity : TemplateActivity(R.layout.activity_main) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        findViewById<Button>(R.id.btnNewGame).setOnClickListener {
            startActivity(Intent(this, NewGameActivity::class.java))
        }
        findViewById<Button>(R.id.btnContinue).setOnClickListener { TODO() }
        findViewById<Button>(R.id.btnStatistics).setOnClickListener { TODO() }
        findViewById<Button>(R.id.btnSettings).setOnClickListener { TODO() }
    }
}
