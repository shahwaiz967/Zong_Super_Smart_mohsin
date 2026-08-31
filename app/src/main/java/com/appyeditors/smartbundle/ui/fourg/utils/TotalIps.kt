package com.quick.sim.packages.hub.ui.fourg.utils

import com.google.gson.annotations.SerializedName

data class TotalIps(
    @SerializedName("area")
    var area: String?,
    @SerializedName("country")
    var country: String?,
    @SerializedName("density")
    var density: String?,
    @SerializedName("population")
    var population: String?
)