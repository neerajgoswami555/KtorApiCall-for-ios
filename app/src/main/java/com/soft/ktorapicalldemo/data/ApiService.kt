package com.soft.ktorapicalldemo.data

import com.soft.ktorapicalldemo.model.DummyImage
import com.soft.ktorapicalldemo.model.ImageResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ApiService(private val httpClient: HttpClient = KtorClient.httpClient) {

    // limit=0 returns every product, select returns only the fields the app needs.
    // Dispatchers.IO keeps the JSON parsing off the main thread
    suspend fun getImages(): List<DummyImage> = withContext(Dispatchers.IO) {
        val response: ImageResponse = httpClient.get("products") {
            parameter("limit", 0)
            parameter("select", "title,category,images")
        }.body()

        // A product has one or more photos, so turn each photo into its own item
        response.products.flatMap { product ->
            product.images.map { url -> DummyImage(product.title, product.category, url) }
        }
    }
}
