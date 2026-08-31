package com.appyeditors.smartbundle.ui.fourg.utils

import android.net.wifi.ScanResult
import android.net.wifi.WifiManager
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.quick.sim.packages.hub.ui.fourg.utils.TotalIps
//import a5gonly.a5gspeedtest.wifinetworktools.netspeedtest.ltemode.WifiData.modelclasses.TotalIps
//import a5gonly.a5gspeedtest.wifinetworktools.netspeedtest.ltemode.WifiData.modelclasses.WifiDataClass
//import a5gonly.a5gspeedtest.wifinetworktools.netspeedtest.ltemode.WifiData.mvvm.repositries.IpRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject
//new CLASS create karin DI k name sy

@HiltViewModel
class WifiViewModel @Inject constructor(
    private val wifiManager: WifiManager,
    private val ipRepository: IpRepository
) : ViewModel() {
    private var wifiMutableList: MutableLiveData<List<WifiDataClass>> = MutableLiveData()
    val wifiList: LiveData<List<WifiDataClass>> = wifiMutableList

    private var _wifiStrengthDetail: MutableLiveData<Pair<String, Int>> = MutableLiveData()
    val wifiStrengthDetail: LiveData<Pair<String, Int>> = _wifiStrengthDetail

    private var _totalIps: MutableLiveData<List<TotalIps>> = MutableLiveData()
    val totalIps: LiveData<List<TotalIps>> = _totalIps
    fun loadWifiNetwork(newList: List<ScanResult>) = viewModelScope.launch(Dispatchers.IO) {
        wifiMutableList.postValue(newList.map {
            WifiDataClass(it).also { wifi ->
                wifi.isConnected = it.BSSID.equals(wifiManager.connectionInfo.bssid)
            }
        })
    }

    fun setWifiStrengthDetail(detail: Pair<String, Int>) =
        viewModelScope.launch(Dispatchers.IO) {
            _wifiStrengthDetail.postValue(detail)
        }

    fun loadTotalIps() = viewModelScope.launch {
        ipRepository.loadTotalIps().collectLatest {
            _totalIps.value = it
        }
    }

}