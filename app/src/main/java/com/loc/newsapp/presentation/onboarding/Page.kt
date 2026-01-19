package com.loc.newsapp.presentation.onboarding

import androidx.annotation.DrawableRes
import com.loc.newsapp.R

data class Page(
    val title: String,
    val description: String,
    @DrawableRes val image: Int
)

val pages = listOf(
    Page(
        title = "1",
        description = "Des 1",
        image = R.drawable.onboarding1
    ),
    Page(
        title = "2",
        description = "Des 2",
        image = R.drawable.onboarding2
    ),
    Page(
        title = "3",
        description = "Des 3",
        image = R.drawable.onboarding3
    ),
)
