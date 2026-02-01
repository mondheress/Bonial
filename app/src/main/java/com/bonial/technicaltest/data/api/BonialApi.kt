package com.bonial.technicaltest.data.api

import com.bonial.technicaltest.data.model.ShelfResponse
import retrofit2.Response
import retrofit2.http.GET

interface BonialApi {
    @GET("shelf.json")
    suspend fun getShelf(): Response<ShelfResponse>
}