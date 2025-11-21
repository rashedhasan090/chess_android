package com.example.chess.logic

enum class PieceType { PAWN, ROOK, KNIGHT, BISHOP, QUEEN, KING }
enum class PieceColor { WHITE, BLACK }

data class Piece(val type: PieceType, val color: PieceColor)

data class Position(val row: Int, val col: Int)

class GameEngine {
    val board = Array(8) { arrayOfNulls<Piece>(8) }
    var turn = PieceColor.WHITE
    var isGameOver = false
    var winner: PieceColor? = null

    init {
        resetBoard()
    }

    fun resetBoard() {
        // Clear board
        for (r in 0..7) for (c in 0..7) board[r][c] = null

        // Pawns
        for (c in 0..7) {
            board[1][c] = Piece(PieceType.PAWN, PieceColor.BLACK)
            board[6][c] = Piece(PieceType.PAWN, PieceColor.WHITE)
        }

        // Rooks
        board[0][0] = Piece(PieceType.ROOK, PieceColor.BLACK)
        board[0][7] = Piece(PieceType.ROOK, PieceColor.BLACK)
        board[7][0] = Piece(PieceType.ROOK, PieceColor.WHITE)
        board[7][7] = Piece(PieceType.ROOK, PieceColor.WHITE)

        // Knights
        board[0][1] = Piece(PieceType.KNIGHT, PieceColor.BLACK)
        board[0][6] = Piece(PieceType.KNIGHT, PieceColor.BLACK)
        board[7][1] = Piece(PieceType.KNIGHT, PieceColor.WHITE)
        board[7][6] = Piece(PieceType.KNIGHT, PieceColor.WHITE)

        // Bishops
        board[0][2] = Piece(PieceType.BISHOP, PieceColor.BLACK)
        board[0][5] = Piece(PieceType.BISHOP, PieceColor.BLACK)
        board[7][2] = Piece(PieceType.BISHOP, PieceColor.WHITE)
        board[7][5] = Piece(PieceType.BISHOP, PieceColor.WHITE)

        // Queens
        board[0][3] = Piece(PieceType.QUEEN, PieceColor.BLACK)
        board[7][3] = Piece(PieceType.QUEEN, PieceColor.WHITE)

        // Kings
        board[0][4] = Piece(PieceType.KING, PieceColor.BLACK)
        board[7][4] = Piece(PieceType.KING, PieceColor.WHITE)

        turn = PieceColor.WHITE
        isGameOver = false
        winner = null
    }

    fun movePiece(from: Position, to: Position): Boolean {
        if (isGameOver) return false

        val piece = board[from.row][from.col] ?: return false
        if (piece.color != turn) return false

        // Basic validation (simplified for MVP)
        // In a real app, we'd check legal moves for each piece type
        if (isValidMove(piece, from, to)) {
            // Capture logic
            if (board[to.row][to.col]?.type == PieceType.KING) {
                isGameOver = true
                winner = turn
            }

            board[to.row][to.col] = piece
            board[from.row][from.col] = null
            turn = if (turn == PieceColor.WHITE) PieceColor.BLACK else PieceColor.WHITE
            return true
        }
        return false
    }

    private fun isValidMove(piece: Piece, from: Position, to: Position): Boolean {
        // Prevent moving to same square
        if (from == to) return false

        // Prevent capturing own pieces
        val target = board[to.row][to.col]
        if (target != null && target.color == piece.color) return false

        val dr = to.row - from.row
        val dc = to.col - from.col

        return when (piece.type) {
            PieceType.PAWN -> {
                val direction = if (piece.color == PieceColor.WHITE) -1 else 1
                // Move forward 1
                if (dc == 0 && dr == direction && target == null) return true
                // Move forward 2 (initial)
                if (dc == 0 && dr == 2 * direction && target == null && board[from.row + direction][from.col] == null) {
                    if (piece.color == PieceColor.WHITE && from.row == 6) return true
                    if (piece.color == PieceColor.BLACK && from.row == 1) return true
                }
                // Capture
                if (Math.abs(dc) == 1 && dr == direction && target != null) return true
                false
            }
            PieceType.ROOK -> (dr == 0 || dc == 0) && isPathClear(from, to)
            PieceType.BISHOP -> Math.abs(dr) == Math.abs(dc) && isPathClear(from, to)
            PieceType.QUEEN -> (dr == 0 || dc == 0 || Math.abs(dr) == Math.abs(dc)) && isPathClear(from, to)
            PieceType.KNIGHT -> (Math.abs(dr) == 2 && Math.abs(dc) == 1) || (Math.abs(dr) == 1 && Math.abs(dc) == 2)
            PieceType.KING -> Math.abs(dr) <= 1 && Math.abs(dc) <= 1
        }
    }

    private fun isPathClear(from: Position, to: Position): Boolean {
        val dr = Integer.signum(to.row - from.row)
        val dc = Integer.signum(to.col - from.col)
        
        var r = from.row + dr
        var c = from.col + dc
        
        while (r != to.row || c != to.col) {
            if (board[r][c] != null) return false
            r += dr
            c += dc
        }
        return true
    }
}
