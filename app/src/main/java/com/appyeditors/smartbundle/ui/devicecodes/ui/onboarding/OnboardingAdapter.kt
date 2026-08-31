package com.appyeditors.smartbundle.ui.devicecodes.ui.onboarding

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentPagerAdapter

class OnboardingAdapter(
    fm: FragmentManager,
    private val fragments: List<Fragment>
) : FragmentPagerAdapter(fm, BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT) {

    override fun getCount(): Int = fragments.size
    override fun getItem(position: Int): Fragment = fragments[position]
}
