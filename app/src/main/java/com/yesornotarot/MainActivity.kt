package com.yesornotarot

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.yesornotarot.presentation.MainViewModel
import com.yesornotarot.presentation.about.AboutScreen
import com.yesornotarot.presentation.deck.DeckScreen
import com.yesornotarot.presentation.result.ResultScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TarotApp()
                }
            }
        }
    }
}

@Composable
fun TarotApp(
    viewModel: MainViewModel = viewModel()
) {
    val navController = rememberNavController()
    val currentCard by viewModel.currentCard.collectAsState()

    NavHost(navController = navController, startDestination = "deck") {
        composable("deck") {
            DeckScreen(
                onDrawCard = {
                    viewModel.drawCard()
                    navController.navigate("result")
                },
                onNavigateToAbout = {
                    navController.navigate("about")
                }
            )
        }
        composable("result") {
            ResultScreen(
                card = currentCard,
                onGoBack = {
                    viewModel.clearCard()
                    navController.popBackStack("deck", false)
                }
            )
        }
        composable("about") {
            AboutScreen(
                onGoBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
