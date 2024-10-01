package com.example.hardiktestjcdaggerhilt.data.remote.dto

import android.os.Parcelable
import com.example.hardiktestjcdaggerhilt.domain.model.TvShowResponseItem
import com.google.gson.annotations.SerializedName

//class TvShowResponseDto : ArrayList<TvShowResponseDtoItem>()

data class TvShowResponseDtoItem(
    @SerializedName("_links")
    val links: Links = Links(),
    val averageRuntime: Int = 0,
    val dvdCountry: DvdCountry? = DvdCountry(),
    val ended: String? = "",
    val externals: Externals = Externals(),
    val genres: List<String> = listOf(),
    val id: Int = 0,
    val image: Image = Image(),
    val language: String = "",
    val name: String = "",
    val network: Network? = Network(),
    val officialSite: String? = "",
    val premiered: String = "",
    val rating: Rating = Rating(),
    val runtime: Int? = 0,
    val schedule: Schedule = Schedule(),
    val status: String = "",
    val summary: String = "",
    val type: String = "",
    val updated: Int = 0,
    val url: String = "",
    val webChannel: WebChannel? = WebChannel(),
    val weight: Int = 0
)

fun TvShowResponseDtoItem.toTvShowResponseItem(): TvShowResponseItem {
    return TvShowResponseItem(
        id = id,
        image = image,
        name = name
    )
}