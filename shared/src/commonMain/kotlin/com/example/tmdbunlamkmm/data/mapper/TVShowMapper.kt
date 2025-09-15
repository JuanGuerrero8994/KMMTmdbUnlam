package com.example.tmdbunlamkmm.android.data.mapper


import com.example.tmdbunlamkmm.android.data.core.Constants.POSTER_URL
import com.example.tmdbunlamkmm.android.data.core.Constants.POSTER_URL_DEFAULT
import com.example.tmdbunlamkmm.android.data.model.response.tvShow.EpisodeResponse
import com.example.tmdbunlamkmm.android.data.model.response.tvShow.SeasonDetailResponse
import com.example.tmdbunlamkmm.android.data.model.response.tvShow.SeasonResponse
import com.example.tmdbunlamkmm.android.data.model.response.tvShow.TVShowDetailResponse
import com.example.tmdbunlamkmm.android.data.model.response.tvShow.TvShowResponse
import com.example.tmdbunlamkmm.android.domain.model.Episode
import com.example.tmdbunlamkmm.android.domain.model.Season
import com.example.tmdbunlamkmm.android.domain.model.TVShow
import com.example.tmdbunlamkmm.android.domain.model.TVShowDetail

object TVShowMapper {
    private fun toDomain(tvShowResponse: TvShowResponse): TVShow {
        val posterUrl = tvShowResponse.posterPath?.let {
            "${POSTER_URL.trimEnd('/')}/${it.trimStart('/')}"
        } ?: POSTER_URL_DEFAULT

        return TVShow(
            id = tvShowResponse.id,
            title = tvShowResponse.title,
            overview = tvShowResponse.overview,
            posterUrl = posterUrl,
            releaseDate = tvShowResponse.firstAirDate,
            voteAverage = tvShowResponse.voteAverage,
            voteCount = tvShowResponse.voteCount,
            popularity = tvShowResponse.popularity,
            adult = tvShowResponse.adult
        )
    }

    fun toDomainList(tvShowResponseList: List<TvShowResponse>): List<TVShow> = tvShowResponseList.map { toDomain(it) }

    // 🔹 Mapper para detalle de TVShow
    fun toDomainDetail(response: TVShowDetailResponse): TVShowDetail {
        val posterUrl = response.posterPath?.let {
            "${POSTER_URL.trimEnd('/')}/${it.trimStart('/')}"
        } ?: POSTER_URL_DEFAULT

        return TVShowDetail(
            id = response.id,
            name = response.name,
            overview = response.overview ?: "",
            posterPath = posterUrl,
            firstAirDate = response.firstAirDate ?: "",
            numberOfSeasons = response.numberOfSeasons ?: 0,
            numberOfEpisodes = response.numberOfEpisodes ?: 0,
            seasons = response.seasons.map { toDomainSeason(it) }
        )
    }

    // 🔹 Mapper para Season
    private fun toDomainSeason(response: SeasonResponse): Season {
        val posterUrl = response.posterPath?.let {
            "${POSTER_URL.trimEnd('/')}/${it.trimStart('/')}"
        } ?: POSTER_URL_DEFAULT

        return Season(
            seasonNumber = response.seasonNumber,
            episodeCount = response.episodeCount ?: 0,
            posterPath = posterUrl,
            name = response.name ?: ""
        )
    }

    // 🔹 Mapper para SeasonDetail → lista de Episodios
    fun toDomainEpisodes(response: SeasonDetailResponse): List<Episode> =
        response.episodes.map { toDomainEpisode(it) }

    private fun toDomainEpisode(response: EpisodeResponse): Episode {
        val stillUrl = response.stillPath?.let {
            "${POSTER_URL.trimEnd('/')}/${it.trimStart('/')}"
        } ?: POSTER_URL_DEFAULT

        return Episode(
            id = response.id,
            name = response.name,
            episodeNumber = response.episodeNumber,
            overview = response.overview ?: "",
            airDate = response.airDate ?: "",
            stillPath = stillUrl
        )
    }
}
