package com.nammahomestay.ui.inquiry

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nammahomestay.model.Inquiry
import com.nammahomestay.utils.FirebaseHelper
import kotlinx.coroutines.launch

class InquiryViewModel : ViewModel() {

    private val _inquiries = MutableLiveData<List<Inquiry>>()
    val inquiries: LiveData<List<Inquiry>> = _inquiries

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    fun loadInquiries() {
        viewModelScope.launch {
            _loading.value = true
            _inquiries.value = FirebaseHelper.getInquiries()
            _loading.value = false
        }
    }

    fun markRead(inquiryId: String) {
        viewModelScope.launch {
            FirebaseHelper.markInquiryRead(inquiryId)
            loadInquiries()
        }
    }
}