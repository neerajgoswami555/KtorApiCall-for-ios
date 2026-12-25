package com.soft.ktorapicalldemo.data

import android.util.Log
import com.soft.ktorapicalldemo.BuildConfig
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object KtorClient {

    private const val BASE_URL = "https://dummyjson.com/"
    private const val TAG = "KtorClient"
    private const val MAX_LOG_LENGTH = 3000 // Logcat cuts off longer messages

    val httpClient: HttpClient by lazy {
        HttpClient(OkHttp) {
            // Throw an exception for 3xx, 4xx and 5xx responses (Ktor does not by default)
            expectSuccess = true

            // Added to the start of every request path
            defaultRequest {
                url(BASE_URL)
            }

            // Converts the JSON response into @Serializable classes
            install(ContentNegotiation) {
                json(Json { ignoreUnknownKeys = true })
            }

            // Prints the request and JSON response in Logcat (tag: KtorClient), debug builds only
            install(Logging) {
                level = if (BuildConfig.DEBUG) LogLevel.BODY else LogLevel.NONE
                logger = object : Logger {
                    override fun log(message: String) {
                        message.chunked(MAX_LOG_LENGTH).forEach { Log.d(TAG, it) }
                    }
                }
            }
        }
    }
}
