package dev.lyrjie.yeyegram.domain

class GuessField(
    val width: Int,
    val height: Int,
    val state: List<Guess?> = List(width * height) { null },
) : List<Guess?> by state {

    operator fun get(coordinate: Coordinate): Guess? {
        return state[coordinate.toIndex(this)]
    }

    fun copy(
        state: List<Guess?> = this.state,
    ): GuessField {
        require(this.state.size == state.size)
        return GuessField(
            width = width,
            height = height,
            state = state,
        )
    }
}
