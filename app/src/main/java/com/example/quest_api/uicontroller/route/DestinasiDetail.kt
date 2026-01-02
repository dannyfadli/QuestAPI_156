package com.example.quest_api.uicontroller.route

import com.example.quest_api.R


object DestinasiDetail : DestinasiNavigasi {
    override val route = "detail_siswa"
    override val titleRes = R.string.detail_siswa

    @Suppress("ktlint:standard:property-naming")
    const val itemIdArg = "idSiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}