package com.example.tmdbunlamkmm

import app.cash.sqldelight.db.SqlDriver
import io.ktor.client.HttpClient


interface Platform {
    val name: String
}

expect fun getPlatform(): Platform

expect fun createHttpClient(): HttpClient

