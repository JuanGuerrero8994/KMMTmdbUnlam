package com.example.tmdbunlamkmm.android.domain.usecases

import com.example.tmdbunlamkmm.android.data.core.Resource
import com.example.tmdbunlamkmm.android.domain.repository.TVShowRepository
import kotlinx.coroutines.flow.Flow

class TVShowUseCase(
    private val repository: TVShowRepository
) {
    suspend operator fun invoke(action: TVShowAction): Flow<Resource<*>> {
        return when (action) {
            is TVShowAction.GetTopRated -> repository.getTVShowTopRated()
            is TVShowAction.GetDetail -> repository.getTVShowDetail(action.id)
            is TVShowAction.GetSeasonDetail -> repository.getSeasonDetail(action.id, action.seasonNumber)
        }
    }
}