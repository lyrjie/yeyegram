package dev.lyrjie.yeyegram.domain

data class Coordinate(
    val row: Int,
    val column: Int,
)

fun Coordinate.toIndex(field: GuessField): Int {
    require(row in 0..<field.height) { "Row is out of field bounds" }
    require(column in 0..<field.width) { "Column is out of field bounds" }
    return row * field.width + column
}
