package dev.lyrjie.yeyegram.di

import dev.lyrjie.yeyegram.domain.GuessFieldUpdater
import dev.lyrjie.yeyegram.ui.screens.main.MainViewModel
import dev.lyrjie.yeyegram.ui.screens.nonogram.NonogramViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    viewModelOf(::MainViewModel)
    viewModelOf(::NonogramViewModel)
    singleOf(::GuessFieldUpdater)
}