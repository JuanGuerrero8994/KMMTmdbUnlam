package com.example.tmdbunlamkmm.android.domain.repository

import com.example.tmdbunlamkmm.android.data.core.Resource
import com.example.tmdbunlamkmm.android.domain.model.Cast
import com.example.tmdbunlamkmm.android.domain.model.Movie
import com.example.tmdbunlamkmm.android.domain.model.MovieDetail
import com.example.tmdbunlamkmm.android.domain.model.Person
import kotlinx.coroutines.flow.Flow

interface MovieRepository {
    //REMOTE
    suspend fun getPopularMovies(): Flow<Resource<List<Movie>>>
    suspend fun getTopRatedMovies():Flow<Resource<List<Movie>>>
    suspend fun getDetailMovie(movieId:Int):Flow<Resource<MovieDetail>>
    suspend fun getMovieCast(movieId: Int): Flow<Resource<List<Cast>>>
    suspend fun getMovieSimilar(movieId: Int):Flow<Resource<List<Movie>>>
    suspend fun getPersonDetails(personId:Int):Flow<Resource<Person>>
    suspend fun getMoviesForActor(personId:Int):Flow<Resource<List<Movie>>>

}