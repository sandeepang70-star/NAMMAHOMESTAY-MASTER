package com.nammahomestay.ui.profile

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.nammahomestay.databinding.FragmentEditProfileBinding
import com.nammahomestay.model.HomeStay
import com.nammahomestay.utils.FirebaseHelper
import kotlinx.coroutines.launch

class EditProfileFragment : Fragment() {

    private var _binding: FragmentEditProfileBinding? = null
    private val binding get() = _binding!!
    private var currentHomeStay: HomeStay? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEditProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        lifecycleScope.launch {
            currentHomeStay = FirebaseHelper.getHomeStay()
            currentHomeStay?.let { prefill(it) }
        }

        binding.btnSave.setOnClickListener { saveProfile() }
        binding.btnBack.setOnClickListener { findNavController().popBackStack() }
    }

    private fun prefill(stay: HomeStay) {
        binding.etPropertyName.setText(stay.propertyName)
        binding.etHostName.setText(stay.hostName)
        binding.etLocation.setText(stay.location)
        binding.etDailyRate.setText(stay.dailyRate)
        binding.etDescription.setText(stay.description)
        binding.etPhone.setText(stay.phone)
        binding.cbClean.isChecked = stay.isClean
        binding.cbWater.isChecked = stay.hasSafeWater
        binding.cbToilet.isChecked = stay.hasToilet
        binding.cbWifi.isChecked = stay.hasWifi
        binding.cbFamily.isChecked = stay.isFamilyFriendly
    }

    private fun saveProfile() {
        val propertyName = binding.etPropertyName.text.toString().trim()
        val hostName = binding.etHostName.text.toString().trim()
        if (propertyName.isEmpty() || hostName.isEmpty()) {
            Toast.makeText(requireContext(), "Please fill required fields", Toast.LENGTH_SHORT).show()
            return
        }

        val updated = HomeStay(
            id = FirebaseHelper.HOST_ID,
            propertyName = propertyName,
            hostName = hostName,
            location = binding.etLocation.text.toString().trim(),
            dailyRate = binding.etDailyRate.text.toString().trim(),
            description = binding.etDescription.text.toString().trim(),
            phone = binding.etPhone.text.toString().trim(),
            photoUrls = currentHomeStay?.photoUrls ?: emptyList(),
            isClean = binding.cbClean.isChecked,
            hasSafeWater = binding.cbWater.isChecked,
            hasToilet = binding.cbToilet.isChecked,
            hasWifi = binding.cbWifi.isChecked,
            isFamilyFriendly = binding.cbFamily.isChecked,
            isVerified = (binding.cbClean.isChecked && binding.cbWater.isChecked && binding.cbToilet.isChecked)
        )

        lifecycleScope.launch {
            FirebaseHelper.saveHomeStay(updated)
            Toast.makeText(requireContext(), "Profile saved! 🏡", Toast.LENGTH_SHORT).show()
            findNavController().popBackStack()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}