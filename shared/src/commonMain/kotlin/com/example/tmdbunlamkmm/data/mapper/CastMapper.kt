package com.example.tmdbunlamkmm.android.data.mapper


import com.example.tmdbunlamkmm.android.data.core.Constants.NOT_AVAILABLE
import com.example.tmdbunlamkmm.android.data.core.Constants.POSTER_URL
import com.example.tmdbunlamkmm.android.data.core.Constants.POSTER_URL_DEFAULT
import com.example.tmdbunlamkmm.android.data.model.response.credits.CastResponse
import com.example.tmdbunlamkmm.android.domain.model.Cast

object CastMapper {
    private fun toDomain(castResponse: CastResponse): Cast {
        val posterUrl = castResponse.profilePath?.let {
            "${POSTER_URL.trimEnd('/')}/${it.trimStart('/')}"
        } ?: POSTER_URL_DEFAULT

        return Cast(
            id = castResponse.id,
            name = castResponse.name?: NOT_AVAILABLE,
            character = castResponse.character ?: NOT_AVAILABLE,
            profilePath = posterUrl

        )
    }

    fun toDomainList(castResponseList: List<CastResponse>): List<Cast> = castResponseList.map { toDomain(it) }
}