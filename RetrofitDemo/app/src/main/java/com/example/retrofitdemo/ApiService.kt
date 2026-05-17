package com.example.retrofitdemo

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("news")
    fun getNews(

        @Query("apikey")
        apiKey: String,

        @Query("country")
        country: String = "us",

        @Query("language")
        language: String = "en"

    ): Call<NewsResponse>
}
