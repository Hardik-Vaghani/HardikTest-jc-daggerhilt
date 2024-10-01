package com.example.hardiktestjcdaggerhilt.data.repository

import com.example.hardiktestjcdaggerhilt.common.Resource
import com.example.hardiktestjcdaggerhilt.data.remote.ApiInterface
import com.example.hardiktestjcdaggerhilt.data.remote.dto.TvShowResponseDtoItem
import com.example.hardiktestjcdaggerhilt.domain.repository.TvShowRepository
import dagger.hilt.android.scopes.ActivityRetainedScoped
import retrofit2.Response
import javax.inject.Inject


//@ActivityRetainedScoped
class TvShowRepositoryImpl @Inject constructor(private val apiInterface: ApiInterface) : TvShowRepository {
    override suspend fun getTvShow(): Resource<Response<List<TvShowResponseDtoItem>>> {
        return try {
            // Emit loading state
            Resource.Loading(data = null)

            // Make the API call to get TV shows
            val response = apiInterface.getTvShows()

            // Check if the response is successful
            if (response.isSuccessful) {
                // Emit success state with the response body
                Resource.Success(response)
            } else {
                // Emit error state with the error message
                Resource.Error("Failed to fetch TV shows")
            }
        } catch (e: Exception) {
            // Emit error state with the exception
            Resource.Error("Network error: ${e.message}")
        }
    }
}