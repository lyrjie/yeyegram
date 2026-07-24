package dev.lyrjie.yeyegram.domain

class GuessFieldUpdater {
    fun set(
        guessField: GuessField,
        coordinate: Coordinate,
        guess: Guess? = guessField.state[coordinate.toIndex(guessField)].next(),
    ): GuessField {
        val newState = guessField.state.toMutableList()
        val index = coordinate.toIndex(guessField)
        newState[index] = guess
        return guessField.copy(newState)
    }
}