package com.sardor.testcreateator.adapters

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.sardor.testcreateator.models.Tests
import com.sardor.testcreateator.ui.ViewPagerTest

class ViewPagerAdapter(fr: Fragment, val testList: MutableList<Tests>) : FragmentStateAdapter(fr) {
    override fun getItemCount() = testList.size

    override fun createFragment(position: Int): Fragment {
        return ViewPagerTest.newInstance(testList[position])
    }
}