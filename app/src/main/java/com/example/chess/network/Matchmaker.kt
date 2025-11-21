package com.example.chess.network

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

data class Player(val id: String, val name: String, val rating: Int, val country: String)

object Matchmaker {
    // Simulated pool of players
    private val mockPlayers = listOf(
        Player("1", "GrandmasterGarry", 2800, "RU"),
        Player("2", "MagnusC", 2850, "NO"),
        Player("3", "HikaruN", 2750, "US"),
        Player("4", "DingL", 2780, "CN")
    )

    fun findMatch(): Flow<Player> = flow {
        delay(2000) // Simulate network latency
        emit(mockPlayers.random())
    }

    fun getTournaments(): List<Tournament> {
        return listOf(
            Tournament("1", "Global Blitz Cup", "Online", "1000 Players"),
            Tournament("2", "Grand Prix 2024", "Paris", "500 Players"),
            Tournament("3", "Candidates Tournament", "Toronto", "8 Players")
        )
    }
}

data class Tournament(val id: String, val name: String, val location: String, val participants: String)
