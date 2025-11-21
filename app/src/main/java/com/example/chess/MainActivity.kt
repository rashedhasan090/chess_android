package com.example.chess

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.chess.logic.GameEngine
import com.example.chess.ui.ChessBoard
import com.example.chess.ui.TournamentScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val gameEngine = GameEngine()
        
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    var currentScreen by remember { mutableStateOf("tournament") }

                    if (currentScreen == "tournament") {
                        TournamentScreen(onTournamentSelected = {
                            currentScreen = "game"
                            gameEngine.resetBoard()
                        })
                    } else {
                        Column {
                            Button(
                                onClick = { currentScreen = "tournament" },
                                modifier = Modifier.padding(8.dp)
                            ) {
                                Text("Back to Tournaments")
                            }
                            ChessBoard(gameEngine)
                        }
                    }
                }
            }
        }
    }
}
