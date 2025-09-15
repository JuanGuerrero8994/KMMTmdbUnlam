package com.example.tmdbunlamkmm.android.data.mapper

import MovieDetailResponse
import com.example.tmdbunlamkmm.android.data.core.Constants.NOT_AVAILABLE
import com.example.tmdbunlamkmm.android.data.core.Constants.POSTER_URL
import com.example.tmdbunlamkmm.android.data.core.Constants.POSTER_URL_DEFAULT
import com.example.tmdbunlamkmm.android.data.model.response.movie.MovieResponse
import com.example.tmdbunlamkmm.android.domain.model.Movie
import com.example.tmdbunlamkmm.android.domain.model.MovieDetail

object MovieMapper {
    private fun toDomain(movieResponse: MovieResponse): Movie {
        val posterUrl = movieResponse.posterPath?.let {
            "${POSTER_URL.trimEnd('/')}/${it.trimStart('/')}"
        } ?: POSTER_URL_DEFAULT

        return Movie(
            id = movieResponse.id,
            title = movieResponse.title ?: NOT_AVAILABLE,
            overview = movieResponse.overview ?: NOT_AVAILABLE,
            posterUrl = posterUrl,
            releaseDate = movieResponse.releaseDate ?: NOT_AVAILABLE,
            voteAverage = movieResponse.voteAverage ?: 0.0,
            voteCount = movieResponse.voteCount ?: 0,
            popularity = movieResponse.popularity ?: 0.0,
            adult = movieResponse.adult
        )
    }

    fun toDomainList(movieResponseList: List<MovieResponse>): List<Movie> =
        movieResponseList.map { toDomain(it) }

    fun toDomainDetail(movieDetailResponse: MovieDetailResponse): MovieDetail {
        return MovieDetail(
            id = movieDetailResponse.id ?: -1, // Provide a default value for non-nullable fields
            title = movieDetailResponse.title ?: NOT_AVAILABLE, // Provide a default value
            overview = movieDetailResponse.overview,
            posterUrl = movieDetailResponse.posterPath?.let {
                "${POSTER_URL.trimEnd('/')}/${
                    it.trimStart(
                        '/'
                    )
                }"
            },
            backdropUrl = movieDetailResponse.backdropPath?.let {
                "${POSTER_URL.trimEnd('/')}/${it.trimStart('/')}"
            },
            releaseDate = movieDetailResponse.releaseDate,
            voteAverage = movieDetailResponse.voteAverage,
            voteCount = movieDetailResponse.voteCount,
            popularity = movieDetailResponse.popularity,
            adult = movieDetailResponse.adult,
            collection = movieDetailResponse.belongsToCollection?.let { belongToCollection ->
                MovieDetail.BelongsToCollection(
                    id = belongToCollection.id ?: 0,
                    name = belongToCollection.name,
                    posterPath = belongToCollection.posterPath?.let { "${POSTER_URL.trim()}$it" },
                    backdropPath = belongToCollection.backdropPath?.let { "${POSTER_URL.trim()}$it" }
                )
            },
            budget = movieDetailResponse.budget,
            revenue = movieDetailResponse.revenue,
            runtime = movieDetailResponse.runtime,
            genres = movieDetailResponse.genres?.map {
                MovieDetail.Genre(
                    id = it.id ?: 0,
                    name = it.name ?: NOT_AVAILABLE
                )
            },
            tagline = movieDetailResponse.tagline,
            status = movieDetailResponse.status
        )
    }


    fun toDomainMoviesForActor(cast: List<MovieResponse>): List<Movie> = cast.map { toDomain(it) }

}