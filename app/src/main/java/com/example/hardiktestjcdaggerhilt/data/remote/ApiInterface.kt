package com.example.hardiktestjcdaggerhilt.data.remote

import com.example.hardiktestjcdaggerhilt.common.Resource
import com.example.hardiktestjcdaggerhilt.data.remote.dto.TvShowResponseDtoItem
import retrofit2.Response
import retrofit2.http.GET

interface ApiInterface {
    @GET("shows")
    suspend fun getTvShows() : Response<List<TvShowResponseDtoItem>>
}
