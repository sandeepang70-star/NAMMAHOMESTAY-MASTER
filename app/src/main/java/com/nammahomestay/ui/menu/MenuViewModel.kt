package com.nammahomestay.ui.menu

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammahomestay.model.MenuItem
import com.nammahomestay.utils.FirebaseHelper
import kotlinx.coroutines.launch
import java.util.UUID

class MenuViewModel : ViewModel() {

    private val _menuItems = MutableLiveData<List<MenuItem>>()
    val menuItems: LiveData<List<MenuItem>> = _menuItems

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    private val _saveSuccess = MutableLiveData<Boolean>()
    val saveSuccess: LiveData<Boolean> = _saveSuccess

    fun loadMenu() {
        viewModelScope.launch {
            _loading.value = true
            _menuItems.value = FirebaseHelper.getMenuItems()
            _loading.value = false
        }
    }

    fun addMenuItem(name: String, description: String, isVeg: Boolean) {
        viewModelScope.launch {
            val item = MenuItem(
                id = UUID.randomUUID().toString(),
                name = name,
                description = description,
                isVeg = isVeg,
                isAvailableToday = true
            )
            FirebaseHelper.saveMenuItem(item)
            _saveSuccess.value = true
            loadMenu()
        }
    }

    fun toggleAvailability(item: MenuItem) {
        viewModelScope.launch {
            FirebaseHelper.saveMenuItem(item.copy(isAvailableToday = !item.isAvailableToday))
            loadMenu()
        }
    }

    fun deleteMenuItem(itemId: String) {
        viewModelScope.launch {
            FirebaseHelper.deleteMenuItem(itemId)
            loadMenu()
        }
    }
}