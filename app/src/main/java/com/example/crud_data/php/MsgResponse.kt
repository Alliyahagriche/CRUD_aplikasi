package com.example.crud_data.php

import com.google.gson.annotations.SerializedName

data class MsgResponse(
    @SerializedName("status")
    val status: String? = null,
    
    @SerializedName("message")
    val message: String? = null
)
