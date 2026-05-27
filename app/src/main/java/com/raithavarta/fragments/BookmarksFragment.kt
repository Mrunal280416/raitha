package com.raithavarta.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.raithavarta.activities.MainActivity
import com.raithavarta.adapters.TipCardAdapter
import com.raithavarta.databinding.FragmentBookmarksBinding

class BookmarksFragment : Fragment() {
    private var _binding: FragmentBookmarksBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentBookmarksBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val viewModel = (requireActivity() as MainActivity).viewModel
        val adapter = TipCardAdapter(viewModel::toggleBookmark)
        binding.bookmarkPager.adapter = adapter
        viewModel.bookmarkedTips.observe(viewLifecycleOwner) {
            adapter.submitList(it)
            binding.emptyState.visibility = if (it.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
