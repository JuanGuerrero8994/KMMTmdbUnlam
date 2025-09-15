package com.example.tmdbunlamkmm.android.domain.model


data class Episode(
    val id: Int,
    val name: String,
    val overview: String,
    val airDate: String?,
    val stillPath: String?,
    val episodeNumber: Int,
)

