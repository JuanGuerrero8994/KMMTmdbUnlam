package com.example.tmdbunlamkmm.android.data.model.response.person

import com.example.tmdbunlamkmm.android.data.model.response.movie.MovieResponse
import kotlinx.serialization.Serializable

@Serializable
data class CombinedCreditsResponse(
    val cast: List<MovieResponse>
)