package com.example.tmdbunlamkmm.android.data.model.response.movie

import kotlinx.serialization.Serializable

@Serializable
data class MovieForActorResponse(
    val cast: List<MovieResponse>? = null
)