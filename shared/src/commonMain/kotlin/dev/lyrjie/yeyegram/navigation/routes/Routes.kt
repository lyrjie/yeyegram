package dev.lyrjie.yeyegram.navigation.routes

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Route : NavKey

@Serializable
data object MainRoute : Route

@Serializable
data object NonogramRoute : Route
