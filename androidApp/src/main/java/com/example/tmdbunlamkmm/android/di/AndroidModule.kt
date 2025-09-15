package com.example.tmdbunlamkmm.android.di

import com.example.tmdbunlamkmm.android.presentation.screen.movie.MovieViewModel
import com.example.tmdbunlamkmm.android.presentation.screen.tvShowTopRated.TVShowViewModel
import org.koin.compose.viewmodel.dsl.viewModel
import org.koin.dsl.module

val uiModule = module {
    viewModel { MovieViewModel(get()) }
    viewModel { TVShowViewModel(get()) }
}

val androidModule = listOf(uiModule)