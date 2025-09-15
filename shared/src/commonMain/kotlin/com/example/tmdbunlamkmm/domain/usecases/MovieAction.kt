package com.example.tmdbunlamkmm.android.domain.usecases



sealed class MovieAction {
    //REMOTE
    data object GetPopular : MovieAction()
    data object GetTopRated : MovieAction()
    data class GetDetail(val id: Int) : MovieAction()
    data class GetCast(val id: Int) : MovieAction()
    data class GetSimilar(val id: Int) : MovieAction()
    data class GetDetailPerson(val id: Int) : MovieAction()
    data class GetMoviesForActor(val id: Int) : MovieAction()
    data class GetMovieTrailer(val id: Int) : MovieAction()

}
