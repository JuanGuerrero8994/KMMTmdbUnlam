package com.example.tmdbunlamkmm.android.data.source.remote

object Endpoints {


    const val BASE_URL = "https://api.themoviedb.org/3"

    // MOVIES
    const val POPULAR_MOVIES = "movie/popular"

    const val TOP_RATED_MOVIES ="movie/top_rated"

    const val MOVIE_DETAIL = "/movie/{movie_id}"

    const val MOVIE_CREDITS  ="/movie/{movie_id}/credits"

    const val MOVIE_SIMILAR = "/movie/{movie_id}/similar"

    //VIDEO
    const val MOVIE_VIDEOS = "movie/{movie_id}/videos"


    //PERSON
    const val PERSON_DETAIL = "/person/{person_id}"

    const val PERSON_MOVIE_CREDITS = "/person/{person_id}/movie_credits"


    // TV or SERIES
    const val TOP_RATED_TV_SHOW ="tv/top_rated"
    private const val TV_DETAIL_PATH = "tv/{tv_id}"
    private const val TV_SHOW_CREDITS_PATH = "tv/{tv_id}/credits"
    private const val TV_SHOW_SEASON_DETAILS_PATH = "tv/{tv_id}/season/{season_number}"


    fun tvShowDetail(tvId: Int) = TV_DETAIL_PATH.replace("{tv_id}", tvId.toString())
    fun tvShowCredits(tvId: Int) = TV_SHOW_CREDITS_PATH.replace("{tv_id}", tvId.toString())
    fun tvSeasonDetail(tvId: Int, seasonNumber: Int) =
        TV_SHOW_SEASON_DETAILS_PATH
            .replace("{tv_id}", tvId.toString())
            .replace("{season_number}", seasonNumber.toString())

}
