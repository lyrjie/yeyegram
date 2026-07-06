package dev.lyrjie.yeyegram.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.saveable.rememberSerializable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import androidx.savedstate.compose.serialization.serializers.SnapshotStateListSerializer
import dev.lyrjie.yeyegram.navigation.routes.MainRoute
import dev.lyrjie.yeyegram.navigation.routes.NonogramRoute
import dev.lyrjie.yeyegram.navigation.routes.Route
import dev.lyrjie.yeyegram.ui.screens.main.MainScreen
import dev.lyrjie.yeyegram.ui.screens.nonogram.NonogramScreen

@Composable
fun AppContent() {
    val backStack = rememberSerializable(
        serializer = SnapshotStateListSerializer()
    ) {
        mutableStateListOf<Route>(MainRoute)
    }
    NavDisplay(
        backStack = backStack,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
        ),
        entryProvider = entryProvider {
            entry<MainRoute> {
                MainScreen(
                    backStack = backStack,
                )
            }
            entry<NonogramRoute> { NonogramScreen() }
        },
    )
}