package com.sardor.testcreateator.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.sardor.testcreateator.models.Catigory
import com.sardor.testcreateator.models.Tests

class LiveDataList : ViewModel() {
    val testsLiveData : MutableLiveData<MutableList<Tests>> = MutableLiveData()
    val catigorysLiveData : MutableLiveData<MutableList<Catigory>> = MutableLiveData()

    fun getTests() : MutableLiveData<MutableList<Tests>> {
        return testsLiveData
    }

    fun getCatigory() : MutableLiveData<MutableList<Catigory>> {
        return catigorysLiveData
    }
}