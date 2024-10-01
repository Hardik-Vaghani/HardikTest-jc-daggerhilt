package com.example.hardiktestjcdaggerhilt.domain.repository

import com.example.hardiktestjcdaggerhilt.common.Resource
import com.example.hardiktestjcdaggerhilt.data.remote.dto.TvShowResponseDtoItem
import retrofit2.Response

interface TvShowRepository {
    suspend fun getTvShow(): Resource<Response<List<TvShowResponseDtoItem>>>
}