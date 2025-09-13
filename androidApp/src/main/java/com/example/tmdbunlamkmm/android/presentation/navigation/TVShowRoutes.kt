package com.example.tmdbunlamkmm.android.presentation.navigation


object TVShowRoutes {
    fun tvShowDetail(tvId: Int) = "tvShowDetail/$tvId"
    fun seasonDetail(tvId: Int, seasonNumber: Int) = "seasonDetail/$tvId/$seasonNumber"
}