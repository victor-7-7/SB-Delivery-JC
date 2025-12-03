package ru.skillbranch.sbdelivery.data.network.res

import com.squareup.moshi.Json
import java.io.Serializable

data class ReviewRes(
    @param:Json(name = "author")
    val name: String,
    @param:Json(name = "createdAt")
    val date: Long,
    val rating: Int,
    @param:Json(name = "text")
    val message: String
) : Serializable