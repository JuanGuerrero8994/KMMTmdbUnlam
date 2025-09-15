package com.example.tmdbunlamkmm.android.domain.usecases

import com.example.tmdbunlamkmm.android.data.core.Resource
import com.example.tmdbunlamkmm.android.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow

class MovieUseCase(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(action: MovieAction): Flow<Resource<*>> {
        return when (action) {
            //REMOTE
            is MovieAction.GetPopular -> repository.getPopularMovies()
            is MovieAction.GetTopRated -> repository.getTopRatedMovies()
            is MovieAction.GetDetail -> repository.getDetailMovie(action.id)
            is MovieAction.GetCast -> repository.getMovieCast(action.id)
            is MovieAction.GetSimilar -> repository.getMovieSimilar(action.id)
            is MovieAction.GetDetailPerson -> repository.getPersonDetails(action.id)
            is MovieAction.GetMoviesForActor -> repository.getMoviesForActor(action.id)
            is MovieAction.GetMovieTrailer -> repository.getDetailMovie(action.id)

        }
    }
}