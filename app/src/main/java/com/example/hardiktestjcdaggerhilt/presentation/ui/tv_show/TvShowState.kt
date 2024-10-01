package com.example.hardiktestjcdaggerhilt.presentation.ui.tv_show

import com.example.hardiktestjcdaggerhilt.domain.model.TvShowResponseItem

data class TvShowState(
    val isLoading: Boolean = true,
    val tvShows: List<TvShowResponseItem> = emptyList(),
    val error: String = ""
)
