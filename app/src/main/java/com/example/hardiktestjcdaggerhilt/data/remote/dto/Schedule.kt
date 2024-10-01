package com.example.hardiktestjcdaggerhilt.data.remote.dto

import android.os.Parcelable


data class Schedule(
    val days: List<String> = listOf(),
    val time: String = ""
)