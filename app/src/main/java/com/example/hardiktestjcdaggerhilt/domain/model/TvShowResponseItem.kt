package com.example.hardiktestjcdaggerhilt.domain.model

import com.example.hardiktestjcdaggerhilt.data.remote.dto.Image

data class TvShowResponseItem (
    val id: Int = 0,
    val image: Image = Image(),
    val name: String = "",
)