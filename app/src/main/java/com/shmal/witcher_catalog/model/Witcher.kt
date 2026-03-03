package com.shmal.witcher_catalog.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

class Witcher(
    @StringRes val titleResourceId: Int,
    @StringRes val descriptionResourceId: Int,
    @DrawableRes val imageResourceId: Int
) {
}