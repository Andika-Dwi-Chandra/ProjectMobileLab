package com.example.andika_3tia.data.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    const val BASE_URL = "https://gxkfubmaazkqewdxctcu.supabase.co/rest/v1/"
    const val API_KEY = "sb_publishable_6FV5VqBi5utIgI91IfDA-g_ERhDkpHE"

    val service: BukuApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(BukuApiService::class.java)
    }
}