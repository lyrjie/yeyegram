package dev.lyrjie.yeyegram.domain

enum class Guess { EMPTY, FILLED }

fun Guess?.next(): Guess? {
    return when (this) {
        Guess.EMPTY -> Guess.FILLED
        Guess.FILLED -> null
        null -> Guess.EMPTY
    }
}