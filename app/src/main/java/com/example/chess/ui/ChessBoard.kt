package com.example.chess.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chess.logic.*

@Composable
fun ChessBoard(gameEngine: GameEngine) {
    var selectedPosition by remember { mutableStateOf<Position?>(null) }
    var boardState by remember { mutableStateOf(gameEngine.board.clone()) } // Trigger recomposition
    var turn by remember { mutableStateOf(gameEngine.turn) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(16.dp)
    ) {
        Text(
            text = if (gameEngine.isGameOver) "Winner: ${gameEngine.winner}" else "Turn: $turn",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Box(
            modifier = Modifier
                .aspectRatio(1f)
                .border(2.dp, Color.Black)
        ) {
            Column {
                for (row in 0..7) {
                    Row(modifier = Modifier.weight(1f)) {
                        for (col in 0..7) {
                            val isLightSquare = (row + col) % 2 == 0
                            val squareColor = if (isLightSquare) Color(0xFFF0D9B5) else Color(0xFFB58863)
                            val piece = gameEngine.board[row][col]
                            val isSelected = selectedPosition == Position(row, col)

                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight()
                                    .background(if (isSelected) Color.Green.copy(alpha = 0.5f) else squareColor)
                                    .clickable {
                                        if (selectedPosition == null) {
                                            if (piece != null && piece.color == turn) {
                                                selectedPosition = Position(row, col)
                                            }
                                        } else {
                                            val from = selectedPosition!!
                                            val to = Position(row, col)
                                            if (gameEngine.movePiece(from, to)) {
                                                selectedPosition = null
                                                boardState = gameEngine.board.clone() // Force update
                                                turn = gameEngine.turn
                                            } else {
                                                selectedPosition = null // Deselect or invalid move
                                                // If clicked on own piece, select it instead
                                                if (piece != null && piece.color == turn) {
                                                    selectedPosition = to
                                                }
                                            }
                                        }
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                if (piece != null) {
                                    Text(
                                        text = getPieceSymbol(piece),
                                        fontSize = 32.sp,
                                        color = if (piece.color == PieceColor.WHITE) Color.White else Color.Black
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

fun getPieceSymbol(piece: Piece): String {
    return when (piece.type) {
        PieceType.PAWN -> "♟"
        PieceType.ROOK -> "♜"
        PieceType.KNIGHT -> "♞"
        PieceType.BISHOP -> "♝"
        PieceType.QUEEN -> "♛"
        PieceType.KING -> "♚"
    }
}
