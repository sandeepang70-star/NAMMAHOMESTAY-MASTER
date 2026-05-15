package com.nammahomestay.ui.menu

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.nammahomestay.adapter.MenuAdapter
import com.nammahomestay.databinding.DialogAddMenuItemBinding
import com.nammahomestay.databinding.FragmentDailyMenuBinding

class DailyMenuFragment : Fragment() {

    private var _binding: FragmentDailyMenuBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MenuViewModel by viewModels()
    private lateinit var adapter: MenuAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDailyMenuBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = MenuAdapter(
            onToggle = { viewModel.toggleAvailability(it) },
            onDelete = { viewModel.deleteMenuItem(it.id) }
        )

        binding.rvMenu.layoutManager = LinearLayoutManager(requireContext())
        binding.rvMenu.adapter = adapter

        viewModel.loadMenu()

        viewModel.loading.observe(viewLifecycleOwner) {
            binding.progressBar.visibility = if (it) View.VISIBLE else View.GONE
        }

        viewModel.menuItems.observe(viewLifecycleOwner) { items ->
            adapter.submitList(items)
            binding.tvEmptyMenu.visibility = if (items.isEmpty()) View.VISIBLE else View.GONE
            binding.rvMenu.visibility = if (items.isEmpty()) View.GONE else View.VISIBLE
        }

        viewModel.saveSuccess.observe(viewLifecycleOwner) { success ->
            if (success) {
                Toast.makeText(requireContext(), "Menu updated! 🍛", Toast.LENGTH_SHORT).show()
            }
        }

        binding.fabAddMenuItem.setOnClickListener { showAddMenuDialog() }
    }

    private fun showAddMenuDialog() {
        val dialogBinding = DialogAddMenuItemBinding.inflate(layoutInflater)
        val dialog = MaterialAlertDialogBuilder(requireContext())
            .setTitle("Add Today's Special")
            .setView(dialogBinding.root)
            .setPositiveButton("Add", null) // set null to override later
            .setNegativeButton("Cancel", null)
            .create()

        dialog.setOnShowListener {
            dialog.getButton(android.app.AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                val name = dialogBinding.etDishName.text.toString().trim()
                val desc = dialogBinding.etDishDesc.text.toString().trim()
                val isVeg = dialogBinding.switchVeg.isChecked
                if (name.isEmpty()) {
                    dialogBinding.etDishName.error = "Please enter dish name"
                } else {
                    viewModel.addMenuItem(name, desc, isVeg)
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