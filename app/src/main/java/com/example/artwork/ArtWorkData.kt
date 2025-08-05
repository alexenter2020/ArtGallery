package com.example.artwork

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.artwork.R

data class ArtWork(
    @DrawableRes val imageResId: Int,
    @StringRes val titleResId: Int,
    @StringRes val artistResId: Int,
    @StringRes val yearResId: Int
)

val artworksList = listOf(
    ArtWork(R.drawable.vincent_van_gogh_self_portrait, R.string.artwork_title_self_portrait, R.string.artwork_artist_van_gogh, R.string.artwork_year_self_portrait),
    ArtWork(R.drawable.los_girasoles, R.string.artwork_title_los_girasoles, R.string.artwork_artist_van_gogh, R.string.artwork_year_los_girasoles),
    ArtWork(R.drawable.silla, R.string.artwork_title_silla_con_pipa, R.string.artwork_artist_van_gogh, R.string.artwork_year_silla_con_pipa)
    )