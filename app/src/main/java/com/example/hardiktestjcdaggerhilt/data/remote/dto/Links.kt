package com.example.hardiktestjcdaggerhilt.data.remote.dto

import android.os.Parcelable

data class Links(
    val nextepisode: Nextepisode? = null,
    val previousepisode: Previousepisode = Previousepisode(),
    val self: Self = Self()
)