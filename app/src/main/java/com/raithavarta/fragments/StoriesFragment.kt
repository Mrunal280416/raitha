package com.raithavarta.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.raithavarta.activities.MainActivity
import com.raithavarta.adapters.StoryAdapter
import com.raithavarta.databinding.FragmentStoriesBinding

class StoriesFragment : Fragment() {
    private var _binding: FragmentStoriesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentStoriesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val adapter = StoryAdapter()
        binding.storyRecycler.layoutManager = LinearLayoutManager(requireContext())
        binding.storyRecycler.adapter = adapter
        (requireActivity() as MainActivity).viewModel.stories.observe(viewLifecycleOwner) {
            adapter.submitList(it)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
