package ru.skillbranch.sbdelivery.data.network.res

import com.squareup.moshi.Json

data class DishRes(
    val id: String,
    val name: String,
    val description: String?,
    val image: String?,
    val oldPrice: Int?,
    val price: Int,
    val rating: Float?,
    val likes: Int?,
    val category: String, // ID категории
    val commentsCount: Int?,
    val active: Boolean, // Доступно ли блюдо (нет - удалить из бд)
    @param:Json(name = "isRecommendation")
    val isRecommended: Boolean = false,
    val createdAt: Long,
    val updatedAt: Long
)


