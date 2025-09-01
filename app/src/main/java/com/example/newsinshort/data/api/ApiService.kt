package com.example.newsinshort.data.api

import com.example.newsinshort.data.entity.NewsResponse
import retrofit2.Response
import retrofit2.http.Query
import retrofit2.http.GET

interface ApiService {
    @GET("v2/top-headlines")
    suspend fun getNewsHeadline(
        @Query("country") country: String,
        @Query("apiKey") apiKey: String = "06da47adc9f64abca29d17665b4dfe4f"
    ) : Response<NewsResponse>
}
//GET https://newsapi.org/v2/top-headlines?country=us&apiKey=06da47adc9f64abca29d17665b4dfe4f