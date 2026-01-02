package com.example.quest_api.repositori.container

import com.example.quest_api.repositori.NetworkRepositoryDataSiswa
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import com.example.quest_api.api.service.ServiceApiSiswa
import com.example.quest_api.repositori.RepositoryDataSiswa


class DefaultContainerApp : ContainerApp{
    private val baseurl = "http://10.0.2.2/umyTI/"

    private val json = Json {
        ignoreUnknownKeys = true
        prettyPrint = true
        isLenient = true
    }

    val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    val klien = OkHttpClient.Builder()
        .addInterceptor(logging)
        .build()

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(baseurl)
        .addConverterFactory(
            json.asConverterFactory("application/json".toMediaType())
        )
        .client(klien)
        .build()

    private val retrofitService : ServiceApiSiswa by lazy {
        retrofit.create(ServiceApiSiswa::class.java)
    }

    override val repositoryDataSiswa: RepositoryDataSiswa by lazy {
        NetworkRepositoryDataSiswa(retrofitService)
    }
}