package com.example.andika_3tia.data.model

import com.google.gson.annotations.SerializedName

data class Buku(
    val id: Long,
    val judul: String,
    val penulis: String,
    @SerializedName("created_at")
    val createdAt: String? = null
)