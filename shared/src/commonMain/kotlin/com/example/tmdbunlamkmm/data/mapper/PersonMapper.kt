package com.example.tmdbunlamkmm.android.data.mapper

import com.example.tmdbunlamkmm.android.data.core.Constants.NOT_AVAILABLE
import com.example.tmdbunlamkmm.android.data.core.Constants.POSTER_URL
import com.example.tmdbunlamkmm.android.data.core.Constants.POSTER_URL_DEFAULT
import com.example.tmdbunlamkmm.android.data.model.response.person.PersonResponse
import com.example.tmdbunlamkmm.android.domain.model.Person


object PersonMapper {
    fun toDomain(personResponse: PersonResponse): Person {
        val posterUrl = personResponse.profilePath?.let {
            "${POSTER_URL.trimEnd('/')}/${it.trimStart('/')}"
        } ?: POSTER_URL_DEFAULT

        return Person(
            id = personResponse.id,
            name = personResponse.name ?: NOT_AVAILABLE,
            birthday = personResponse.birthday ?: NOT_AVAILABLE,
            placeOfBirth = personResponse.placeOfBirth ?: NOT_AVAILABLE,
            biography = personResponse.biography ?: NOT_AVAILABLE,
            profilePath = posterUrl,
            knownFor = MovieMapper.toDomainMoviesForActor(personResponse.combinedCredits?.cast ?: emptyList())
        )
    }
}

