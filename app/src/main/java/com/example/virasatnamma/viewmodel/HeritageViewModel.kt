package com.example.virasatnamma.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.virasatnamma.model.CheckIn
import com.example.virasatnamma.model.HeritageSite
import com.example.virasatnamma.repository.HeritageRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class UiState<out T> {
    object Loading : UiState<Nothing>()
    data class Success<T>(val data: T) : UiState<T>()
    data class Error(val message: String) : UiState<Nothing>()
}

class HeritageViewModel : ViewModel() {

    private val repository = HeritageRepository()

    private val _sitesState = MutableStateFlow<UiState<List<HeritageSite>>>(UiState.Loading)
    val sitesState: StateFlow<UiState<List<HeritageSite>>> = _sitesState.asStateFlow()

    private val _detailState = MutableStateFlow<UiState<HeritageSite>>(UiState.Loading)
    val detailState: StateFlow<UiState<HeritageSite>> = _detailState.asStateFlow()

    private val _checkInsState = MutableStateFlow<UiState<List<CheckIn>>>(UiState.Loading)
    val checkInsState: StateFlow<UiState<List<CheckIn>>> = _checkInsState.asStateFlow()

    private val _checkInResult = MutableStateFlow<Boolean?>(null)
    val checkInResult: StateFlow<Boolean?> = _checkInResult.asStateFlow()

    private val _scannedSiteId = MutableStateFlow<String?>(null)
    val scannedSiteId: StateFlow<String?> = _scannedSiteId.asStateFlow()

    init {
        loadHeritageSites()
    }

    fun loadHeritageSites() {
        viewModelScope.launch {
            _sitesState.value = UiState.Loading
            try {
                val sites = repository.getHeritageSites()
                _sitesState.value = UiState.Success(sites)
            } catch (e: Exception) {
                _sitesState.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun loadSiteDetail(siteId: String) {
        viewModelScope.launch {
            _detailState.value = UiState.Loading
            try {
                val site = repository.getHeritageSiteById(siteId)
                if (site != null) {
                    _detailState.value = UiState.Success(site)
                } else {
                    _detailState.value = UiState.Error("Site not found")
                }
            } catch (e: Exception) {
                _detailState.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun performCheckIn(site: HeritageSite) {
        viewModelScope.launch {
            val success = repository.checkIn(site)
            _checkInResult.value = success
        }
    }

    fun resetCheckInResult() {
        _checkInResult.value = null
    }

    fun loadCheckIns() {
        viewModelScope.launch {
            _checkInsState.value = UiState.Loading
            try {
                val checkIns = repository.getCheckIns()
                _checkInsState.value = UiState.Success(checkIns)
            } catch (e: Exception) {
                _checkInsState.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun onQrScanned(qrValue: String) {
        val siteId = repository.getSiteIdFromQr(qrValue)
        _scannedSiteId.value = siteId
    }

    fun resetScannedSite() {
        _scannedSiteId.value = null
    }
}
