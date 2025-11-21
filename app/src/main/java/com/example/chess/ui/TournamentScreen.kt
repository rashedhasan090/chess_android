package com.example.chess.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chess.network.Matchmaker
import com.example.chess.network.Tournament
import kotlinx.coroutines.launch

@Composable
fun TournamentScreen(onTournamentSelected: (Tournament) -> Unit) {
    val tournaments = remember { Matchmaker.getTournaments() }
    val scope = rememberCoroutineScope()
    var isSearching by remember { mutableStateOf(false) }
    var matchStatus by remember { mutableStateOf("Idle") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "International Tournaments",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(tournaments) { tournament ->
                TournamentItem(tournament, onClick = { onTournamentSelected(tournament) })
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                isSearching = true
                matchStatus = "Searching for opponent..."
                scope.launch {
                    Matchmaker.findMatch().collect { opponent ->
                        matchStatus = "Match Found! vs ${opponent.name} (${opponent.country})"
                        isSearching = false
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = !isSearching
        ) {
            Text(if (isSearching) "Finding Match..." else "Quick Play Online")
        }
        
        Text(
            text = matchStatus,
            modifier = Modifier.padding(top = 8.dp).align(Alignment.CenterHorizontally),
            color = Color.Gray
        )
    }
}

@Composable
fun TournamentItem(tournament: Tournament, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = tournament.name, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text(text = "Location: ${tournament.location}", color = Color.Gray)
            Text(text = "Participants: ${tournament.participants}", color = Color.Gray)
        }
    }
}
