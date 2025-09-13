package com.example.tmdbunlamkmm.android.presentation.screen.movie

import com.example.tmdbunlamkmm.android.data.core.Resource
import com.example.tmdbunlamkmm.android.domain.model.Cast
import com.example.tmdbunlamkmm.android.domain.model.Movie
import com.example.tmdbunlamkmm.android.domain.model.MovieDetail
import com.example.tmdbunlamkmm.android.domain.model.Person
import com.example.tmdbunlamkmm.android.domain.usecases.MovieAction
import com.example.tmdbunlamkmm.android.domain.usecases.MovieUseCase
import com.example.tmdbunlamkmm.android.presentation.base.BaseViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class MovieViewModel(private val movieUseCase: MovieUseCase) : BaseViewModel() {

    private val _moviesState = MutableStateFlow<Resource<List<Movie>>>(Resource.Loading)
    val moviesState: StateFlow<Resource<List<Movie>>> get() = _moviesState

    private val _topRatedMoviesState = MutableStateFlow<Resource<List<Movie>>>(Resource.Loading)
    val topRatedMoviesState: StateFlow<Resource<List<Movie>>> get() = _topRatedMoviesState

    private val _movieDetailState = MutableStateFlow<Resource<MovieDetail>>(Resource.Loading)
    val movieDetailState: StateFlow<Resource<MovieDetail>> get() = _movieDetailState

    private val _movieCastState = MutableStateFlow<Resource<List<Cast>>>(Resource.Loading)
    val movieCastState: StateFlow<Resource<List<Cast>>> get() = _movieCastState

    private val _moviesSimilarState = MutableStateFlow<Resource<List<Movie>>>(Resource.Loading)
    val moviesSimilarState: StateFlow<Resource<List<Movie>>> get() = _moviesSimilarState

    private val _personState = MutableStateFlow<Resource<Person>>(Resource.Loading)
    val personState: StateFlow<Resource<Person>> get() = _personState

    private val _moviesForActorState = MutableStateFlow<Resource<List<Movie>>>(Resource.Loading)
    val moviesForActorState : StateFlow<Resource<List<Movie>>> = _moviesForActorState




    fun fetchPopularMovies() = fetchData(_moviesState) { movieUseCase.invoke(MovieAction.GetPopular) as Flow<Resource<List<Movie>>> }
    fun fetchTopRatedMovies() = fetchData(_topRatedMoviesState) { movieUseCase.invoke(MovieAction.GetTopRated) as Flow<Resource<List<Movie>>> }
    fun fetchMovieDetail(movieId: Int) = fetchData(_movieDetailState) {movieUseCase.invoke(MovieAction.GetDetail(movieId)) as Flow<Resource<MovieDetail>> }
    fun fetchMovieCast(movieId: Int) = fetchData(_movieCastState) { movieUseCase.invoke(MovieAction.GetCast(movieId)) as Flow<Resource<List<Cast>>> }
    fun fetchMovieSimilar(movieId: Int) = fetchData(_moviesSimilarState) { movieUseCase.invoke(MovieAction.GetSimilar(movieId)) as Flow<Resource<List<Movie>>> }
    fun fetchDetailPerson(personId: Int) = fetchData(_personState) { movieUseCase.invoke(MovieAction.GetDetailPerson(personId)) as Flow<Resource<Person>> }
    fun fetchMoviesForActor(personId: Int) = fetchData(_moviesForActorState) { movieUseCase.invoke(MovieAction.GetMoviesForActor(personId)) as Flow<Resource<List<Movie>>> }

}