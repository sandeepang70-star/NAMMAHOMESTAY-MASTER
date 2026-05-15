package com.nammahomestay.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammahomestay.model.HomeStay
import com.nammahomestay.utils.FirebaseHelper
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {

    private val _homeStay = MutableLiveData<HomeStay?>()
    val homeStay: LiveData<HomeStay?> = _homeStay

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    fun loadHomeStay() {
        viewModelScope.launch {
            _loading.value = true
            _homeStay.value = FirebaseHelper.getHomeStay()
            _loading.value = false
        }
    }
}