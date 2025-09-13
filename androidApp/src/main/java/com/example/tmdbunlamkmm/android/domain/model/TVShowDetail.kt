package com.example.tmdbunlamkmm.android.domain.model


data class TVShowDetail(
    val id: Int,
    val name: String,
    val overview: String,
    val firstAirDate: String?,
    val posterPath: String?,
    val numberOfSeasons: Int?,
    val numberOfEpisodes: Int?,
    val seasons: List<Season>
)


