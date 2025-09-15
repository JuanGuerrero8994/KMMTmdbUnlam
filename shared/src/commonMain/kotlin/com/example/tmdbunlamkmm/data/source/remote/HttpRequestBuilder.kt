package com.example.tmdbunlamkmm.data.source.remote

import com.example.tmdbunlamkmm.BuildConfig
import com.example.tmdbunlamkmm.android.data.core.Constants
import com.example.tmdbunlamkmm.android.data.source.remote.Endpoints
import io.ktor.client.request.HttpRequestBuilder
import io.ktor.client.request.accept
import io.ktor.http.ContentType
import io.ktor.http.appendPathSegments
import io.ktor.http.takeFrom


fun HttpRequestBuilder.buildUrl(endpoint: String, queryParams: Map<String, String> = emptyMap()) {
    url {
        takeFrom(Endpoints.BASE_URL)
        appendPathSegments(endpoint)
        parameters.append(Constants.API_KEY,BuildConfig.API_KEY)
        queryParams.forEach { (key, value) ->
            parameters.append(key, value)

        }
    }
    accept(ContentType.Application.Json)
}



