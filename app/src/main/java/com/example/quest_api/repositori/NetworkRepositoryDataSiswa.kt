package com.example.quest_api.repositori

import com.example.quest_api.Model.Data.DataSiswa
import com.example.quest_api.api.service.ServiceApiSiswa
import retrofit2.Response

class NetworkRepositoryDataSiswa(
    private val serviceApiSiswa: ServiceApiSiswa,
) : RepositoryDataSiswa {
    override suspend fun getDataSiswa(): List<DataSiswa> = serviceApiSiswa.getSiswa()

    override suspend fun postDataSiswa(dataSiswa: DataSiswa): Response<Void> = serviceApiSiswa.postSiswa(dataSiswa)

    override suspend fun getSatuSiswa(id: Int): DataSiswa = serviceApiSiswa.getSatuSiswa(id)

    override suspend fun editSatuSiswa(
        id: Int,
        dataSiswa: DataSiswa,
    ): Response<Void> = serviceApiSiswa.editSatuSiswa(id, dataSiswa)

    override suspend fun hapusSatuSiswa(id: Int): Response<Void> =
        serviceApiSiswa
            .hapusSatuSiswa(id)
}