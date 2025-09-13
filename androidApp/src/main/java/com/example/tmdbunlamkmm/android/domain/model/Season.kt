package com.example.tmdbunlamkmm.android.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

data class Season(
    val seasonNumber: Int,
    val episodeCount: Int? = null,
    val posterPath: String? = null,
    val name: String? = null
)
