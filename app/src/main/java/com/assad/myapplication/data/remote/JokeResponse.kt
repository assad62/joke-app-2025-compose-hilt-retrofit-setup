package com.assad.myapplication.data.remote

import com.google.gson.annotations.SerializedName

data class JokeResponse(
    @SerializedName("error")
    val error: Boolean,

    @SerializedName("type")
    val type: String, // "single" or "twopart"

    // For "single" type
    @SerializedName("joke")
    val joke: String?,

    // For "twopart" type
    @SerializedName("setup")
    val setup: String?,
    @SerializedName("delivery")
    val delivery: String?
)