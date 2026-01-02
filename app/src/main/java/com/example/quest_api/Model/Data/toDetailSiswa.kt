package com.example.quest_api.Model.Data


fun DataSiswa.toDetailSiswa(): DetailSiswa =
    DetailSiswa(
        id = id,
        nama = nama,
        alamat = alamat,
        telpon = telpon,
    )