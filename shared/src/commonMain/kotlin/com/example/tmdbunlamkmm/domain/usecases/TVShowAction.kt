package com.example.tmdbunlamkmm.android.domain.usecases

sealed class TVShowAction {
    data object GetTopRated : TVShowAction()
    data class GetDetail(val id: Int) : TVShowAction()
    data class GetSeasonDetail(val id: Int, val seasonNumber: Int) : TVShowAction()
}