package com.example.hardiktestjcdaggerhilt.presentation.ui.tv_show

import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.Recomposer
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.hardiktestjcdaggerhilt.common.Constants.TAG
import com.example.hardiktestjcdaggerhilt.common.Resource
import com.example.hardiktestjcdaggerhilt.data.getData
import com.example.hardiktestjcdaggerhilt.data.remote.dto.toTvShowResponseItem
import com.example.hardiktestjcdaggerhilt.domain.model.TvShowResponseItem
import com.example.hardiktestjcdaggerhilt.domain.repository.TvShowRepository
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers.IO
import kotlinx.coroutines.launch
import java.lang.Exception
import javax.inject.Inject

@HiltViewModel
class TvShowViewModel @Inject constructor(private val tvShowRepository: TvShowRepository) :
    ViewModel() {

    private val _tvShowResponse = mutableStateOf(TvShowState())
    val tvShowResponse: State<TvShowState> get() = _tvShowResponse

    init {
        Log.e(TAG, "TvShowViewModel->init{}: ")
        getAllTvShows()
    }

    private fun getAllTvShows() = viewModelScope.launch {
        tvShowRepository.getTvShow().let { response ->
            when (response) {
                is Resource.Success -> {
                    try {
                        _tvShowResponse.value = _tvShowResponse.value.copy(
                            isLoading = false,
                            tvShows = response.data?.body()?.map { it.toTvShowResponseItem() }
                                ?: emptyList()
                        )
                    } catch (e: Exception) {
                        _tvShowResponse.value =
                            _tvShowResponse.value.copy(error = e.message ?: "Error")
                    }
                }

                is Resource.Error -> {
                    _tvShowResponse.value = _tvShowResponse.value.copy(error = response.message!!)
                }

                is Resource.Loading -> {
                    _tvShowResponse.value = _tvShowResponse.value.copy(isLoading = true)
                }
            }
        }
//        getData().let {
//            _tvShowResponse.value = _tvShowResponse.value.copy(
//                isLoading = false,
//                tvShows = it
//            )
//        }
    }
}