package com.example.quest_api.viewmodel.provider

import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.quest_api.viewmodel.DetailViewModel
import com.example.quest_api.viewmodel.EditViewModel
import com.example.quest_api.viewmodel.EntryViewModel
import com.example.quest_api.viewmodel.HomeViewModel

object ProviderViewModel {
    val Factory =
        viewModelFactory {
            initializer {
                HomeViewModel(
                    aplikasiDataSiswa()
                        .container
                        .repositoryDataSiswa,
                )
            }
            initializer {
                EntryViewModel(
                    aplikasiDataSiswa()
                        .container
                        .repositoryDataSiswa,
                )
            }
            initializer {
                DetailViewModel(
                    this.createSavedStateHandle(),
                    aplikasiDataSiswa().container.repositoryDataSiswa,
                )
            }
            initializer {
                EditViewModel(
                    this.createSavedStateHandle(),
                    aplikasiDataSiswa().container.repositoryDataSiswa,
                )
            }
        }
}