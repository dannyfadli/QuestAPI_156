package com.example.quest_api.repositori

import android.app.Application
import com.example.quest_api.repositori.container.ContainerApp
import com.example.quest_api.repositori.container.DefaultContainerApp

class AplikasiDataSiswa : Application() {
    lateinit var container: ContainerApp

    override fun onCreate() {
        super.onCreate()
        this.container = DefaultContainerApp()
    }
}