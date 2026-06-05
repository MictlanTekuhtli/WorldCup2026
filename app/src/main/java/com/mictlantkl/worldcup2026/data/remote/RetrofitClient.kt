package com.mictlantkl.worldcup2026.data.remote

import com.mictlantkl.worldcup2026.BuildConfig
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // Endpoint alternativo proporcionado por el profesor
    private const val BASE_URL = "https://www.computomovil.com/2026-2/"

    val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
/* End point oficial
object RetrofitClient {
    private const val BASE_URL = "https://v3.football.api-sports.io/"

    private val client = OkHttpClient.Builder()
        .addInterceptor { chain ->
            val request = chain.request().newBuilder()
                .addHeader("x-apisports-key", BuildConfig.API_SPORTS_KEY)
                .build()
            chain.proceed(request)
        }
        .build()

    val apiService: ApiService by lazy {
        android.util.Log.d("API_KEY", "API Key: ${BuildConfig.API_SPORTS_KEY}")
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
*/