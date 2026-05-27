package com.raithavarta.fragments

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.raithavarta.R
import com.raithavarta.activities.MainActivity
import com.raithavarta.databinding.FragmentAskExpertBinding

class AskExpertFragment : Fragment() {
    private var _binding: FragmentAskExpertBinding? = null
    private val binding get() = _binding!!
    private var imageUri: Uri? = null

    private val imagePicker = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            imageUri = result.data?.data
            Glide.with(binding.cropPreview).load(imageUri).centerCrop().into(binding.cropPreview)
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAskExpertBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val viewModel = (requireActivity() as MainActivity).viewModel
        binding.cropSpinner.adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, viewModel.cropTypes.drop(1))
        binding.uploadButton.setOnClickListener {
            imagePicker.launch(Intent(Intent.ACTION_PICK).apply { type = "image/*" })
        }
        binding.askButton.setOnClickListener {
            val crop = binding.cropSpinner.selectedItem?.toString().orEmpty()
            val question = binding.questionInput.text?.toString().orEmpty()
            if (question.isBlank()) {
                binding.questionInputLayout.error = getString(R.string.question_hint)
            } else {
                binding.questionInputLayout.error = null
                viewModel.askExpert(crop, question)
            }
        }
        viewModel.aiResponse.observe(viewLifecycleOwner) { response ->
            binding.aiResult.visibility = if (response == null) View.GONE else View.VISIBLE
            response ?: return@observe
            binding.aiSummary.text = response.summary
            binding.aiAction.text = response.action
            binding.aiPest.text = response.pestControl
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
