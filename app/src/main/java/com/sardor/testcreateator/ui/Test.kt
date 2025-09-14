package com.sardor.testcreateator.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayout.Tab
import com.sardor.testcreateator.adapters.ViewPagerAdapter
import com.sardor.testcreateator.database.MyDatabase
import com.sardor.testcreateator.databinding.FragmentTestBinding
import com.sardor.testcreateator.models.Tests
import com.sardor.testcreateator.utils.Lists.tests
import com.sardor.testcreateator.viewmodel.LiveDataList

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class Test : Fragment() {

    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    private var binding: FragmentTestBinding? = null
    lateinit var viewPagerAdapter: ViewPagerAdapter
    lateinit var liveDataList: LiveDataList
    lateinit var myDatabase: MyDatabase
    private var catId: Long = 0
    private val TAG = "TEST"
    private var testList: MutableList<Tests> = mutableListOf()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentTestBinding.inflate(layoutInflater)
        myDatabase = MyDatabase(requireContext())
        liveDataList = ViewModelProvider(requireActivity())[LiveDataList::class.java]
        catId = arguments?.getLong("catId")!!
        testList = tests.filter { it.testId == catId }.toMutableList().shuffled().toMutableList()
        val shuffledTests = testList.map { test ->
            val shuffledAnswers = listOf(test.a, test.b, test.c, test.d).shuffled()
            Tests(id = test.testId, question = test.question, a = shuffledAnswers[0], b = shuffledAnswers[1], c = shuffledAnswers[2], d = shuffledAnswers[3], correct_answer = test.correct_answer, testId = test.testId)
        }
        binding?.apply {
            for (i in 0 until 25) {
                tablayout.addTab(tablayout.newTab().setText("${i + 1}-savol"))
            }
            tablayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener{
                override fun onTabSelected(tab: Tab?) {
                    if (tab != null) {
                        viewPager.currentItem = tab.position
                    }
                }
                override fun onTabUnselected(tab: Tab?) {}
                override fun onTabReselected(tab: Tab?) {}
            })
            viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback(){
                override fun onPageSelected(position: Int) {
                    super.onPageSelected(position)
                    tablayout.selectTab(tablayout.getTabAt(position))
                }
            })
            viewPagerAdapter = ViewPagerAdapter(this@Test, shuffledTests.take(25).toMutableList())
            viewPager.adapter = viewPagerAdapter

        }

        return binding?.root
    }

    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            Test().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}