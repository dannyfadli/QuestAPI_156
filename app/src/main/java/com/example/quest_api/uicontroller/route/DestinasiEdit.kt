package com.example.quest_api.uicontroller.route

import com.example.quest_api.R

object DestinasiEdit : DestinasiNavigasi {
    override val route = "item_edit"
    override val titleRes = R.string.edit_siswa

    @Suppress("ktlint:standard:property-naming")
    const val itemIdArg = "idSiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}