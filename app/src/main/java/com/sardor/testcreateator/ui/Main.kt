package com.sardor.testcreateator.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.SearchView
import androidx.lifecycle.ViewModelProvider
import com.sardor.testcreateator.R
import com.sardor.testcreateator.adapters.CatigorysAdapter
import com.sardor.testcreateator.database.MyDatabase
import com.sardor.testcreateator.databinding.FragmentMainBinding
import com.sardor.testcreateator.models.Catigory
import com.sardor.testcreateator.utils.Lists.catigorys
import com.sardor.testcreateator.utils.Lists.tests
import com.sardor.testcreateator.viewmodel.LiveDataList
import java.util.Locale

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class Main : Fragment() {
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    private var binding: FragmentMainBinding? = null
    lateinit var liveDataList: LiveDataList
    lateinit var myDatabase: MyDatabase
    lateinit var catigorysAdapter: CatigorysAdapter
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentMainBinding.inflate(layoutInflater)
        liveDataList = ViewModelProvider(requireActivity())[LiveDataList::class.java]
        myDatabase = MyDatabase(requireContext())
        getCatigorys()
        catigorysAdapter = CatigorysAdapter(catigorys) { catigory ->
            val bundle = Bundle()
            val fr = Test()
            bundle.putLong("catId", catigory.id)
            fr.arguments = bundle
            requireActivity().supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container_view, fr)
                .addToBackStack(null)
                .commit()
        }
        liveDataList.getCatigory().observe(requireActivity()) {
            catigorysAdapter.updateList(it)
        }
        binding?.apply {
            catigoryRv.adapter = catigorysAdapter
            addTest.setOnClickListener {
                requireActivity().supportFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container_view, AddTest())
                    .addToBackStack(null)
                    .commit()
            }
            searchview.setOnQueryTextListener(object : SearchView.OnQueryTextListener{
                override fun onQueryTextSubmit(query: String?): Boolean {
                    filter(query!!)
                    return false
                }

                override fun onQueryTextChange(newText: String?): Boolean {
                    filter(newText!!)
                    return false
                }
            })
        }

        return binding?.root

    }

    private fun filter(text: String) {
        var catigory: MutableList<Catigory> = mutableListOf()
        for (i in 0 until catigorys.size) {
            if (catigorys[i].name.toLowerCase(Locale.ROOT).contains(text.toLowerCase(Locale.ROOT))) {
                catigory.add(catigorys[i])
            }
        }
        catigorysAdapter.updateList(catigory)
    }

    private fun getCatigorys() {
        catigorys = myDatabase.getCatigory()
        liveDataList.catigorysLiveData.value = catigorys
        tests = myDatabase.getTests()
        liveDataList.testsLiveData.value = tests
    }

    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            Main().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }
}