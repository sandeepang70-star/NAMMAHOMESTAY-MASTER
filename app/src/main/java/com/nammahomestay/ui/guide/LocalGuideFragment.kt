package com.nammahomestay.ui.guide

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.nammahomestay.adapter.LocalSpotAdapter
import com.nammahomestay.databinding.DialogAddSpotBinding
import com.nammahomestay.databinding.FragmentLocalGuideBinding

class LocalGuideFragment : Fragment() {

    private var _binding: FragmentLocalGuideBinding? = null
    private val binding get() = _binding!!
    private val viewModel: GuideViewModel by viewModels()
    private lateinit var adapter: LocalSpotAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLocalGuideBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = LocalSpotAdapter { viewModel.deleteSpot(it.id) }
        binding.rvSpots.layoutManager = LinearLayoutManager(requireContext())
        binding.rvSpots.adapter = adapter

        viewModel.loadSpots()

        viewModel.loading.observe(viewLifecycleOwner) {
            binding.progressBar.visibility = if (it) View.VISIBLE else View.GONE
        }

        viewModel.spots.observe(viewLifecycleOwner) { spots ->
            adapter.submitList(spots)
            binding.tvEmptySpots.visibility = if (spots.isEmpty()) View.VISIBLE else View.GONE
            binding.rvSpots.visibility = if (spots.isEmpty()) View.GONE else View.VISIBLE
        }

        binding.fabAddSpot.setOnClickListener { showAddSpotDialog() }
    }

    private fun showAddSpotDialog() {
        val dialogBinding = DialogAddSpotBinding.inflate(layoutInflater)

        val types = listOf("Waterfall", "Viewpoint", "Temple", "Farm", "Beach", "Other")
        val spinnerAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            types
        ).also { it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }
        dialogBinding.spinnerType.adapter = spinnerAdapter

        val dialog = MaterialAlertDialogBuilder(requireContext())
            .setTitle("Add Secret Spot 🗺️")
            .setView(dialogBinding.root)
            .setPositiveButton("Add", null)
            .setNegativeButton("Cancel", null)
            .create()

        dialog.setOnShowListener {
            dialog.getButton(android.app.AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                val name = dialogBinding.etSpotName.text.toString().trim()
                val desc = dialogBinding.etSpotDesc.text.toString().trim()
                val dist = dialogBinding.etDistance.text.toString().trim()
                val type = dialogBinding.spinnerType.selectedItem.toString()
                if (name.isEmpty()) {
                    dialogBinding.etSpotName.error = "Please enter spot name"
                } else {
                    viewModel.addSpot(name, desc, dist, type)
                    dialog.dismiss()
                }
            }
        }
        dialog.show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}