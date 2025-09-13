package com.example.tmdbunlamkmm.android.data.repository

import com.example.tmdbunlamkmm.android.data.core.Resource
import com.example.tmdbunlamkmm.android.data.mapper.TVShowMapper
import com.example.tmdbunlamkmm.android.data.model.response.tvShow.SeasonDetailResponse
import com.example.tmdbunlamkmm.android.data.model.response.tvShow.TVShowDetailResponse
import com.example.tmdbunlamkmm.android.data.model.response.tvShow.TVShowTopRatedResponse
import com.example.tmdbunlamkmm.android.data.source.remote.Endpoints
import com.example.tmdbunlamkmm.android.data.source.remote.TMDBApi
import com.example.tmdbunlamkmm.android.data.source.remote.buildUrl
import com.example.tmdbunlamkmm.android.domain.model.Episode
import com.example.tmdbunlamkmm.android.domain.model.TVShow
import com.example.tmdbunlamkmm.android.domain.model.TVShowDetail
import com.example.tmdbunlamkmm.android.domain.repository.TVShowRepository
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.serialization.JsonConvertException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow


class TVShowRepositoryImpl(
    private val api: TMDBApi
) : TVShowRepository {
    override suspend fun getTVShowTopRated(): Flow<Resource<List<TVShow>>> = flow{
        emit(Resource.Loading)
        try {
            val response: TVShowTopRatedResponse = api.httpClient.get { buildUrl(endpoint = Endpoints.TOP_RATED_TV_SHOW) }.body()

            val tvMapper = TVShowMapper.toDomainList(response.results)

            emit(Resource.Success(tvMapper))

        } catch (e: JsonConvertException) {
            emit(Resource.Error(Exception("JSON conversion error: ${e.message}")))
        } catch (e: Exception) {
            emit(Resource.Error(Exception("Error fetching tv: ${e.message}")))
        }
    }

    override suspend fun getTVShowDetail(tvShowId: Int): Flow<Resource<TVShowDetail>> = flow {
        emit(Resource.Loading)
        try {
            val response: TVShowDetailResponse = api.httpClient
                .get { buildUrl(endpoint = Endpoints.tvShowDetail(tvShowId)) }
                .body()

            emit(Resource.Success(TVShowMapper.toDomainDetail(response)))
        } catch (e: Exception) {
            emit(Resource.Error(e))
        }
    }

    override suspend fun getSeasonDetail(tvShowId: Int, seasonNumber: Int): Flow<Resource<List<Episode>>> = flow {
        emit(Resource.Loading)
        try {
            val response: SeasonDetailResponse = api.httpClient
                .get { buildUrl(endpoint = Endpoints.tvSeasonDetail(tvShowId, seasonNumber)) }
                .body()

            emit(Resource.Success(TVShowMapper.toDomainEpisodes(response)))
        } catch (e: Exception) {
            emit(Resource.Error(e))
        }
    }

}