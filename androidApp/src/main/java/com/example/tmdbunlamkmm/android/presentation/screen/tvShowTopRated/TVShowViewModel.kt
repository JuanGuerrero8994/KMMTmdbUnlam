package com.example.tmdbunlamkmm.android.presentation.screen.tvShowTopRated

import com.example.tmdbunlamkmm.android.data.core.Resource
import com.example.tmdbunlamkmm.android.domain.model.Episode
import com.example.tmdbunlamkmm.android.domain.model.TVShow
import com.example.tmdbunlamkmm.android.domain.model.TVShowDetail
import com.example.tmdbunlamkmm.android.domain.usecases.TVShowAction
import com.example.tmdbunlamkmm.android.domain.usecases.TVShowUseCase
import com.example.tmdbunlamkmm.android.presentation.base.BaseViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class TVShowViewModel(private val useCase: TVShowUseCase): BaseViewModel() {

    private val _tvShowsState = MutableStateFlow<Resource<List<TVShow>>>(Resource.Loading)
    val tvShowsState: StateFlow<Resource<List<TVShow>>> get() = _tvShowsState

    private val _tvShowDetailState = MutableStateFlow<Resource<TVShowDetail>>(Resource.Loading)
    val tvShowDetailState: StateFlow<Resource<TVShowDetail>> get() = _tvShowDetailState

    private val _seasonDetailState = MutableStateFlow<Resource<List<Episode>>>(Resource.Loading)
    val seasonDetailState: StateFlow<Resource<List<Episode>>> get() = _seasonDetailState


    fun fetchTVShowTopRated() = fetchData(_tvShowsState) { useCase.invoke(TVShowAction.GetTopRated) as Flow<Resource<List<TVShow>>> }
    fun fetchTVShowDetail(tvId: Int) = fetchData(_tvShowDetailState) { useCase.invoke(TVShowAction.GetDetail(tvId)) as Flow<Resource<TVShowDetail>> }
    fun fetchSeasonDetail(tvId: Int, seasonNumber: Int) = fetchData(_seasonDetailState) { useCase.invoke(TVShowAction.GetSeasonDetail(tvId, seasonNumber))  as Flow<Resource<List<Episode>>>}
}