package com.appyeditors.smartbundle.ui.devicecodes.ui.onboarding

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.appyeditors.smartbundle.databinding.FragmentOnboarding3Binding

class OnboardingFragment3 : Fragment() {

    private lateinit var binding: FragmentOnboarding3Binding
    private var nextButtonClickListener: OnNextButtonClickListener? = null
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentOnboarding3Binding.inflate(layoutInflater)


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
    }
}
