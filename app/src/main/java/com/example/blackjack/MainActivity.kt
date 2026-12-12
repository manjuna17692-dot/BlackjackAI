
package com.example.blackjack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                BlackjackScreen()
            }
        }
    }
}

@Composable
fun BlackjackScreen() {
    var playerTotal by remember {
        mutableIntStateOf(0)
    }

    var dealerCard by remember {
        mutableIntStateOf(6)
    }

    var recommendation by remember {
        mutableStateOf("Enter your cards")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            "BLACKJACK AI",
            style = MaterialTheme.typography.headlineLarge
        )

        Text("Your total: $playerTotal")

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = {
                playerTotal += 1
            }) {
                Text("+1")
            }

            Button(onClick = {
                playerTotal += 10
            }) {
                Text("+10")
            }
        }

        OutlinedTextField(
            value = dealerCard.toString(),
            onValueChange = {
                dealerCard = it.toIntOrNull()?.coerceIn(1, 11) ?: 6
            },
            label = { Text("Dealer upcard") }
        )

        Button(
            onClick = {
                recommendation = when {
                    playerTotal == 0 -> "Enter your cards first"
                    playerTotal > 21 -> "BUST"
                    playerTotal >= 17 -> "STAND"
                    else -> "HIT"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Analyze hand")
        }

        ElevatedCard {
            Text(
                recommendation,
                modifier = Modifier.padding(20.dp),
                style = MaterialTheme.typography.headlineMedium
            )
        }

        OutlinedButton(onClick = {
            playerTotal = 0
            dealerCard = 6
            recommendation = "Enter your cards"
        }) {
            Text("Reset")
        }
    }
}
