package com.example.tmdbunlamkmm.android.domain.repository

import com.example.tmdbunlamkmm.android.data.core.Resource
import com.example.tmdbunlamkmm.android.domain.model.Episode
import com.example.tmdbunlamkmm.android.domain.model.TVShow
import com.example.tmdbunlamkmm.android.domain.model.TVShowDetail
import kotlinx.coroutines.flow.Flow

interface TVShowRepository {
    suspend fun getTVShowTopRated(): Flow<Resource<List<TVShow>>>
    suspend fun getTVShowDetail(tvShowId:Int):Flow<Resource<TVShowDetail>>
    suspend fun getSeasonDetail(tvShowId:Int,seasonNumber:Int):Flow<Resource<List<Episode>>>
}