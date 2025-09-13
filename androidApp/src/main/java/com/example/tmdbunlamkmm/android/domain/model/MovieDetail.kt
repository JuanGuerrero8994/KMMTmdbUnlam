package com.example.tmdbunlamkmm.android.domain.model


data class MovieDetail(
    val id: Int,
    val title: String,
    val overview: String? = null,
    val posterUrl: String? = null,
    val backdropUrl: String? = null,
    val releaseDate: String? = null,
    val voteAverage: Double? = null,
    val voteCount: Int? = null,
    val popularity: Double? = null,
    val adult: Boolean? = null,
    val collection: BelongsToCollection? = null,
    val budget: Int? = null,
    val revenue: Int? = null,
    val runtime: Int? = null,
    val genres: List<Genre>?,
    val tagline: String?,
    val status: String?,
    val trailerUrl: String? = null
) {
    data class BelongsToCollection(
        val id: Int,
        val name: String?,
        val posterPath: String?,
        val backdropPath: String?
    )

    data class Genre(
        val id: Int,
        val name: String
    )
}