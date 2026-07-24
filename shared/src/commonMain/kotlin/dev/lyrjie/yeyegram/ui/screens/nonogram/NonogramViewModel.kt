package dev.lyrjie.yeyegram.ui.screens.nonogram

import androidx.lifecycle.ViewModel
import dev.lyrjie.yeyegram.domain.Coordinate
import dev.lyrjie.yeyegram.domain.GuessField
import dev.lyrjie.yeyegram.domain.GuessFieldUpdater
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class NonogramViewModel(
    private val guessFieldUpdater: GuessFieldUpdater,
) : ViewModel() {
    private val _guessField = MutableStateFlow(GuessField(width = 5, height = 5))
    val guessField = _guessField.asStateFlow()

    fun onCellClick(coordinate: Coordinate) {
        _guessField.update { guessField ->
            guessFieldUpdater.set(
                guessField = guessField,
                coordinate = coordinate,
            )
        }
    }
}