package com.raithavarta.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.raithavarta.activities.MainActivity
import com.raithavarta.adapters.CropCategoryAdapter
import com.raithavarta.adapters.TipCardAdapter
import com.raithavarta.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val viewModel = (requireActivity() as MainActivity).viewModel
        val tipAdapter = TipCardAdapter(viewModel::toggleBookmark)
        val categoryAdapter = CropCategoryAdapter(viewModel.cropTypes, viewModel::selectCrop)

        binding.cropRecycler.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.cropRecycler.adapter = categoryAdapter
        binding.tipPager.adapter = tipAdapter
        binding.tipPager.offscreenPageLimit = 1

        viewModel.tips.observe(viewLifecycleOwner) { tipAdapter.submitList(it) }
        viewModel.loading.observe(viewLifecycleOwner) { binding.progressBar.visibility = if (it) View.VISIBLE else View.GONE }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
