package com.shmal.witcher_catalog.data

import com.shmal.witcher_catalog.R
import com.shmal.witcher_catalog.model.Witcher

class Datasource {
    fun loadWitcherList(): List<Witcher>{
        return listOf(
            Witcher(
                titleResourceId = R.string.witcher1,
                descriptionResourceId = R.string.witcher1_description,
                imageResourceId = R.drawable.witcher1
            ),
            Witcher(
                titleResourceId = R.string.witcher2,
                descriptionResourceId = R.string.witcher2_description,
                imageResourceId = R.drawable.witcher2
            ),
            Witcher(
                titleResourceId = R.string.witcher3,
                descriptionResourceId = R.string.witcher3_description,
                imageResourceId = R.drawable.witcher3
            ),
            Witcher(
                titleResourceId = R.string.witcher4,
                descriptionResourceId = R.string.witcher4_description,
                imageResourceId = R.drawable.witcher4
            ),
            Witcher(
                titleResourceId = R.string.witcher5,
                descriptionResourceId = R.string.witcher5_description,
                imageResourceId = R.drawable.witcher5
            ),
            Witcher(
                titleResourceId = R.string.witcher6,
                descriptionResourceId = R.string.witcher6_description,
                imageResourceId = R.drawable.witcher6
            )
        )
    }
}