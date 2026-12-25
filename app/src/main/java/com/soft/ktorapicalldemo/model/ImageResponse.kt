package com.soft.ktorapicalldemo.model

import kotlinx.serialization.Serializable

// JSON returned by https://dummyjson.com/products?limit=0&select=title,category,images
@Serializable
data class ImageResponse(
    val products: List<ProductImages>
)

@Serializable
data class ProductImages(
    val title: String,
    val category: String,
    val images: List<String>
)
