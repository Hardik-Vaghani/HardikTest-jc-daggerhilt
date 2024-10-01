package com.example.hardiktestjcdaggerhilt.data.remote.dto

import android.os.Parcelable


data class WebChannel(
    val country: Country? = Country(),
    val id: Int = 0,
    val name: String = "",
    val officialSite: String? = ""
)