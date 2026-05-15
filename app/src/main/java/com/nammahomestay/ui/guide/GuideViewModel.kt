package com.nammahomestay.ui.guide

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammahomestay.model.LocalSpot
import com.nammahomestay.utils.FirebaseHelper
import kotlinx.coroutines.launch
import java.util.UUID

class GuideViewModel : ViewModel() {

    private val _spots = MutableLiveData<List<LocalSpot>>()
    val spots: LiveData<List<LocalSpot>> = _spots

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    fun loadSpots() {
        viewModelScope.launch {
            _loading.value = true
            _spots.value = FirebaseHelper.getLocalSpots()
            _loading.value = false
        }
    }

    fun addSpot(name: String, description: String, distance: String, type: String) {
        viewModelScope.launch {
            val spot = LocalSpot(
                id = UUID.randomUUID().toString(),
                name = name,
                description = description,
                distanceKm = distance,
                type = type
            )
            FirebaseHelper.saveLocalSpot(spot)
            loadSpots()
        }
    }

    fun deleteSpot(spotId: String) {
        viewModelScope.launch {
            FirebaseHelper.deleteLocalSpot(spotId)
            loadSpots()
        }
    }
}