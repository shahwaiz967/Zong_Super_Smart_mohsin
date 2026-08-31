package com.appyeditors.smartbundle.ui.fourg.utils

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.quick.sim.packages.hub.ui.fourg.utils.TotalIps
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import java.io.BufferedReader
import java.io.InputStreamReader
import javax.inject.Inject

class IpRepository @Inject constructor(@ApplicationContext private val context: Context) {

    fun loadTotalIps() = flow {
        val inputStream = context.assets.open("totalips.json")
        val reader = BufferedReader(InputStreamReader(inputStream))
        val json = reader.readText()
        reader.close()
        val listType = object : TypeToken<List<TotalIps>>() {}.type
        val list: List<TotalIps> = Gson().fromJson(json, listType) ?: emptyList()
        emit(list)
    }.flowOn(Dispatchers.IO)
}