package dev.lyrjie.yeyegram.ui.screens.main

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import dev.lyrjie.yeyegram.navigation.routes.Route
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun MainScreenContent(
    onOpenNonogramClick: () -> Unit,
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.fillMaxSize(),
    ) {
        Button(
            onClick = onOpenNonogramClick,
        ) {
            Text(
                text = "Open Nonogram",
            )
        }
    }
}

@Composable
fun MainScreen(
    backStack: SnapshotStateList<Route>,
) {
    val viewModel = koinViewModel<MainViewModel>()

    LaunchedEffect(viewModel) {
        viewModel.events.collect { event ->
            when (event) {
                is MainViewModel.Event.Navigation -> backStack.add(event.route)
            }
        }
    }

    MainScreenContent(
        onOpenNonogramClick = viewModel::onNonogramClick,
    )
}
