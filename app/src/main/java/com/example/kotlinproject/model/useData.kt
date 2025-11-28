package com.example.kotlinproject.model


import com.google.gson.annotations.SerializedName

data class UserData(
    @SerializedName("email")
    val email: String? = null,

    @SerializedName("userType")
    val userType: String? = null,

    @SerializedName("emailVerified")
    val emailVerified: Boolean? = null,

    @SerializedName("mfaEnabled")
    val mfaEnabled: Boolean? = null,

    @SerializedName("jwtToken")
    val jwtToken: String? = null
)
