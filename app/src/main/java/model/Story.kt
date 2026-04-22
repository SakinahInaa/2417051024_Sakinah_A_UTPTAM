package com.example.a2417051024_sakinah_a_utptam.model

import androidx.annotation.DrawableRes

data class Story(
    val nama: String,
    val deskripsi: String,
    val deskripsiPanjang: String,
    @DrawableRes val imageRes: Int
)

