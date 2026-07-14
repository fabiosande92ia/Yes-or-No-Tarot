package com.yesornotarot.presentation

import androidx.lifecycle.ViewModel
import com.yesornotarot.data.TarotRepository
import com.yesornotarot.domain.TarotCard
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class MainViewModel : ViewModel() {
    private val repository = TarotRepository()

    private val _currentCard = MutableStateFlow<TarotCard?>(null)
    val currentCard: StateFlow<TarotCard?> = _currentCard.asStateFlow()

    fun drawCard() {
        _currentCard.value = repository.drawRandomCard()
    }

    fun clearCard() {
        _currentCard.value = null
    }
}
