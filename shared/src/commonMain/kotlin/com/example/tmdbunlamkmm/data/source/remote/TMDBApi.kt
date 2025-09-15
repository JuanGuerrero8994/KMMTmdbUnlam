package com.example.tmdbunlamkmm.android.data.source.remote

import com.example.tmdbunlamkmm.createHttpClient
import io.github.aakira.napier.DebugAntilog
import io.github.aakira.napier.Napier
import io.ktor.client.HttpClient


class TMDBApi {
    val httpClient: HttpClient by lazy { createHttpClient() }
    init { Napier.base(DebugAntilog()) }
}
