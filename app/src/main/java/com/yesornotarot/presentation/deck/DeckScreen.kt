package com.yesornotarot.presentation.deck

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.yesornotarot.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeckScreen(
    onDrawCard: () -> Unit,
    onNavigateToAbout: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.deck_screen_title)) },
                actions = {
                    TextButton(onClick = onNavigateToAbout) {
                        Text(stringResource(R.string.about_title))
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = onDrawCard,
                modifier = Modifier.padding(16.dp)
            ) {
                Text(stringResource(R.string.draw_card_button))
            }
        }
    }
}
