package com.appyeditors.smartbundle.ui.packages.sms

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentPagerAdapter

class SmsPagerViewAdapter(fm: FragmentManager) : FragmentPagerAdapter(fm) {
    private val lstFragment: MutableList<Fragment> = ArrayList<Fragment>()
    private val lstTitle: MutableList<String?> = ArrayList<String?>()

    override fun getItem(position: Int): Fragment {
        return lstFragment.get(position)
    }

    override fun getCount(): Int {
        return 3
    }

    override fun getPageTitle(position: Int): CharSequence? {
        return lstTitle.get(position)
    }

    fun AddFragment(fragment: Fragment?, title: String?) {
        lstFragment.add(fragment!!)
        lstTitle.add(title)
    }
}