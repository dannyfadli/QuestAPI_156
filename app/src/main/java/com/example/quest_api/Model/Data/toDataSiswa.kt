@file:Suppress("ktlint:standard:filename")

package com.example.quest_api.Model.Data


fun DetailSiswa.toDataSiswa(): DataSiswa =
    DataSiswa(
        id = id,
        nama = nama,
        alamat = alamat,
        telpon = telpon,
    )