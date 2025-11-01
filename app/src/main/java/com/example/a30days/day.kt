package com.example.a30days.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Day(
    val dayNum: Int,
    @StringRes val title: Int,
    @DrawableRes val image: Int,
    @StringRes val description: Int
)