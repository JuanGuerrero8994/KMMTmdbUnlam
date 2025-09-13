package com.example.tmdbunlamkmm.android.di


import com.example.tmdbunlamkmm.android.data.repository.MovieRepositoryImpl
import com.example.tmdbunlamkmm.android.data.repository.TVShowRepositoryImpl
import com.example.tmdbunlamkmm.android.data.source.remote.TMDBApi
import com.example.tmdbunlamkmm.android.domain.repository.MovieRepository
import com.example.tmdbunlamkmm.android.domain.repository.TVShowRepository
import com.example.tmdbunlamkmm.android.domain.usecases.MovieUseCase
import com.example.tmdbunlamkmm.android.domain.usecases.TVShowUseCase
import com.example.tmdbunlamkmm.android.presentation.screen.movie.MovieViewModel
import com.example.tmdbunlamkmm.android.presentation.screen.tvShowTopRated.TVShowViewModel
import io.ktor.client.HttpClient
import org.koin.compose.viewmodel.dsl.viewModel
import org.koin.dsl.module


private val dataModule = module {
    single { HttpClient() }
    single { TMDBApi() }
    single<MovieRepository> { MovieRepositoryImpl(get()) }
    single<TVShowRepository> { TVShowRepositoryImpl(get()) }
}

private val domainModule = module {
    factory { MovieUseCase(get()) }
    factory { TVShowUseCase(get()) }
}



val uiModule = module {
    viewModel { MovieViewModel(get()) }
    viewModel { TVShowViewModel(get()) }
}




var androidModules = listOf(uiModule,domainModule, dataModule)

