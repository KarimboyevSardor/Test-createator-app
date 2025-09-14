package com.sardor.testcreateator.ui

import android.app.AlertDialog
import android.net.Uri
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.lifecycle.ViewModelProvider
import com.sardor.testcreateator.database.MyDatabase
import com.sardor.testcreateator.databinding.CatigoryNameDialogBinding
import com.sardor.testcreateator.databinding.FragmentAddTestBinding
import com.sardor.testcreateator.models.Catigory
import com.sardor.testcreateator.models.Tests
import com.sardor.testcreateator.utils.Lists.catigorys
import com.sardor.testcreateator.utils.Lists.tests
import com.sardor.testcreateator.viewmodel.LiveDataList
import org.apache.poi.hwpf.HWPFDocument
import org.apache.poi.xwpf.usermodel.XWPFDocument
import java.io.InputStream

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class AddTest : Fragment() {
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    private var binding: FragmentAddTestBinding? = null
    lateinit var myDatabase: MyDatabase
    lateinit var liveDataList: LiveDataList
    private var testText = ""
    private val TAG = "ADDTEST"
    private var testList: MutableList<Tests> = mutableListOf()
    private var catigory: Catigory? = null
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentAddTestBinding.inflate(layoutInflater)
        myDatabase = MyDatabase(requireContext())
        liveDataList = ViewModelProvider(requireActivity())[LiveDataList::class.java]
        showCatigoryNameDialog()
        binding?.apply {
            uploadBtn.setOnClickListener {
                selectFile()
            }
            fileSetup.setOnClickListener {
                fileSetup.visibility = View.GONE
                progressBar.visibility = View.VISIBLE
                var test = Tests()
                val list = testText.split(Regex("\\+")).toMutableList()
                for (i in list.indices) {
                    val questionId = list[i].indexOf("=")
                    if (questionId != -1) {
                        val question = list[i].substring(0, questionId)
                        list[i] = list[i].replace(question, "")
                        val javob = list[i].split(Regex("=+")).toMutableList()
                        for (i in 0 until javob.size) {
                            val indexOf = javob[i].indexOf("#")
                            if (indexOf != -1) {
                                javob[i] = javob[i].replace("#", "")
                                test.correct_answer = javob[i].trim()
                            }
                        }
                        test.a = javob[1].trim()
                        test.b = javob[2].trim()
                        test.c = javob[3].trim()
                        test.d = javob[4].trim()
                        test.testId = catigory?.id!!
                        test.question = question
                        myDatabase.setTest(test)
                        tests = myDatabase.getTests()
                        liveDataList.testsLiveData.value = tests
                    }
                }
                tests = myDatabase.getTests()
                liveDataList.testsLiveData.value = testList
                if (tests.isNotEmpty()) {
                    yuklashBtn.isChecked = true
                    catigory?.testCount = tests.filter { it.testId == catigory!!.id }.size.toLong()
                    myDatabase.editCatigory(catigory!!)
                    requireActivity().onBackPressed()
                }
            }
        }
        return binding?.root
    }

    private fun showCatigoryNameDialog() {
        val dialog = AlertDialog.Builder(requireContext()).create()
        val bindingDialog = CatigoryNameDialogBinding.inflate(layoutInflater)
        dialog.setView(bindingDialog.root)
        bindingDialog.apply {
            cancelBtn.setOnClickListener {
                dialog.dismiss()
                requireActivity().onBackPressed()
            }
            savedBtn.setOnClickListener {
                if (testName.text.toString().isNotEmpty()) {
                    catigory = myDatabase.setCatigory(Catigory(0, testName.text.toString(), 0))
                    catigorys.add(catigory!!)
                    liveDataList.catigorysLiveData.value = catigorys
                    binding!!.testNameEt.setText(catigory!!.name)
                    dialog.dismiss()
                }
            }
        }
        dialog.show()
    }

    private val filePickerLauncher =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            uri?.let {
                readFile(it)
            } ?: Toast.makeText(requireContext(), "Fayl tanlanmadi", Toast.LENGTH_SHORT).show()
        }

    private fun selectFile() {
        filePickerLauncher.launch("*/*") // Har qanday faylni tanlash
    }
    private fun readFile(uri: Uri) {
        val inputStream = requireActivity().contentResolver.openInputStream(uri)
        val mimeType = requireActivity().contentResolver.getType(uri)
        when (mimeType) {
            "text/plain" -> { // .txt fayl
                testText = readTextFile(inputStream!!)
            }
            "application/msword" -> { // .doc fayl
                testText = readDocFile(inputStream!!)
            }
            "application/vnd.openxmlformats-officedocument.wordprocessingml.document" -> { // .docx fayl
                testText = readDocxFile(inputStream!!)
            }
            else -> {
                Toast.makeText(requireContext(), "Fayl formati qo‘llab-quvvatlanmaydi", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun readTextFile(inputStream: InputStream): String {
        return inputStream.bufferedReader().use { it.readText() }
    }

    private fun readDocFile(inputStream: InputStream): String {
        return try {
            val doc = HWPFDocument(inputStream) // DOC faylni ochish
            doc.text.toString()
        } catch (e: Exception) {
            "Xato: ${e.message}"
        }
    }

    private fun readDocxFile(inputStream: InputStream): String {
        return try {
            val docx = XWPFDocument(inputStream)
            val textBuilder = StringBuilder()
            for (paragraph in docx.paragraphs) {
                textBuilder.append(paragraph.text).append("\n")
            }
            textBuilder.toString()
        } catch (e: Exception) {
            "Xato: ${e.message}"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }

    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            AddTest().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}