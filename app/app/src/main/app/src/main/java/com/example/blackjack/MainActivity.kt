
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
    var playerCards by remember {
        mutableStateOf(0)
    }

    var dealerValue by remember {
        mutableStateOf("6")
    }

    var result by remember {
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

        Text("Strategy assistant")

        Text("Player cards entered: $playerCards")

        Button(onClick = {
            playerCards++
        }) {
            Text("Add player card")
        }

        OutlinedTextField(
            value = dealerValue,
            onValueChange = { dealerValue = it },
            label = { Text("Dealer upcard value") }
        )

        Button(
            onClick = {
                result = when {
                    playerCards == 0 -> "Enter your cards first"
                    else -> "Manual strategy engine ready for card entry"
                }
            }
        ) {
            Text("Analyze hand")
        }

        Card {
            Text(
                result,
                modifier = Modifier.padding(20.dp)
            )
        }

        OutlinedButton(onClick = {
            playerCards = 0
            result = "Enter your cards"
        }) {
            Text("Reset")
        }
    }
}
