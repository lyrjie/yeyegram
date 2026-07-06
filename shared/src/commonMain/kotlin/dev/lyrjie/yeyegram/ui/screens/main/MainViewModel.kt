package dev.lyrjie.yeyegram.ui.screens.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.lyrjie.yeyegram.navigation.routes.NonogramRoute
import dev.lyrjie.yeyegram.navigation.routes.Route
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val _events = Channel<Event>()
    val events = _events.receiveAsFlow()

    fun onNonogramClick() {
        viewModelScope.launch {
            _events.send(Event.Navigation(NonogramRoute))
        }
    }

    sealed interface Event {
        class Navigation(val route: Route) : Event
    }
}