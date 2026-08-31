package com.appyeditors.smartbundle.ui.devicecodes.ui.onboarding

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.appyeditors.smartbundle.databinding.FragmentOnboarding2Binding

class OnboardingFragment2 : Fragment() {
    private var _binding: FragmentOnboarding2Binding? = null
    private val binding get() = _binding!!
    private var nextButtonClickListener: OnNextButtonClickListener? = null
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOnboarding2Binding.inflate(inflater)

        binding.btnNext.setOnClickListener {
            nextButtonClickListener?.onNextClicked(1)
        }

        return binding.root
    }
    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context is OnNextButtonClickListener) {
            nextButtonClickListener = context
        }
    }
    override fun onDetach() {
        super.onDetach()
        nextButtonClickListener = null
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
