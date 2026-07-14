package com.yesornotarot.domain

data class TarotCard(
    val name: String,
    val uprightMeaning: String,
    val reversedMeaning: String,
    val isUpright: Boolean = true
) {
    val isYes: Boolean
        get() = isUpright
}
