package dev.lyrjie.yeyegram.di

import dev.lyrjie.yeyegram.ui.screens.main.MainViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    viewModelOf(::MainViewModel)
}