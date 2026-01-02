package com.example.quest_api.Model.Data

fun DataSiswa.toUiStateSiswa(isEntryValid: Boolean = false): UiStateSiswa =
    UiStateSiswa(
        detailSiswa = this.toDetailSiswa(),
        isEntryValid = isEntryValid,
    )