package dev.lyrjie.yeyegram.ui.screens.nonogram

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Rectangle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import dev.lyrjie.yeyegram.domain.Coordinate
import dev.lyrjie.yeyegram.domain.Guess
import dev.lyrjie.yeyegram.domain.GuessField
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun NonogramScreenContent(
    guessField: State<GuessField>,
    onCellClick: (coordinate: Coordinate) -> Unit,
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp)
            .aspectRatio(1f),
    ) {
        Column {
            for (row in 0..<guessField.value.height) {
                Row(
                    modifier = Modifier.weight(1f),
                ) {
                    for (column in 0..<guessField.value.width) {
                        val coordinate = Coordinate(row, column)
                        val icon = when (guessField.value[coordinate]) {
                            Guess.EMPTY -> Icons.Filled.Close
                            Guess.FILLED -> Icons.Filled.Rectangle
                            null -> null
                        }
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                                .clickable { onCellClick(Coordinate(row, column)) }
                                .border(
                                    width = 1.dp,
                                    color = Color.Black,
                                ),
                        ) {
                            if (icon != null) {
                                Image(
                                    imageVector = icon,
                                    contentDescription = null,
                                    modifier = Modifier.fillMaxSize(),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun NonogramScreen() {
    val viewModel = koinViewModel<NonogramViewModel>()

    NonogramScreenContent(
        guessField = viewModel.guessField.collectAsState(),
        onCellClick = viewModel::onCellClick,
    )
}