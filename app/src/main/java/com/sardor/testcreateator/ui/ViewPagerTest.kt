package com.sardor.testcreateator.ui

import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.sardor.testcreateator.R
import com.sardor.testcreateator.databinding.FragmentViewPagerTestBinding
import com.sardor.testcreateator.models.Tests

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class ViewPagerTest : Fragment() {
    private var param1: Tests? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getParcelable(ARG_PARAM1)
//            param2 = it.getString(ARG_PARAM2)
        }
    }

    private var binding: FragmentViewPagerTestBinding? = null
    private var belgilandi: String = ""
    private val TAG = "VIEWPAGERTEST"
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentViewPagerTestBinding.inflate(layoutInflater)

        binding?.apply {
            tvQuestion.text = param1!!.question
            aBtn.text = param1!!.a
            bBtn.text = param1!!.b
            cBtn.text = param1!!.c
            dBtn.text = param1!!.d
            radioGroup.setOnCheckedChangeListener { group, checkedId ->
                when (checkedId) {
                    aBtn.id -> {
                        belgilandi = aBtn.text.toString()
                    }
                    bBtn.id -> {
                        belgilandi = bBtn.text.toString()
                    }
                    cBtn.id -> {
                        belgilandi = cBtn.text.toString()
                    }
                    dBtn.id -> {
                        belgilandi = dBtn.text.toString()
                    }
                }
            }
            belgilashBtn.setOnClickListener {
                Log.d(TAG, "onCreateView: $belgilandi, ${param1!!.correct_answer}")
                if (belgilandi != "") {
                    if (param1!!.correct_answer == belgilandi) {
                        isTrue.text = "Javob to'g'ri"
                        isTrue.setTextColor(Color.GREEN)
                    } else {
                        isTrue.text = "Javob noto'g'ri"
                        isTrue.setTextColor(Color.RED)
                    }
                }
            }
        }

        return binding?.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }

    companion object {
        @JvmStatic
        fun newInstance(param1: Tests) =
            ViewPagerTest().apply {
                arguments = Bundle().apply {
                    putParcelable(ARG_PARAM1, param1)
//                    putString(ARG_PARAM2, param2)
                }
            }
    }
}