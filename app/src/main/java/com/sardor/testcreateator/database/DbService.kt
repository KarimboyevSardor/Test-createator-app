package com.sardor.testcreateator.database

import com.sardor.testcreateator.models.Catigory
import com.sardor.testcreateator.models.Tests

interface DbService {
    fun getTests() : MutableList<Tests>

    fun getTestId(testId: Long) : MutableList<Tests>

    fun setTest(test: Tests)

    fun editTest(test: Tests)

    fun deleteTest(testId: Long)

    fun getCatigory() : MutableList<Catigory>

    fun setCatigory(catigory: Catigory) : Catigory

    fun editCatigory(catigory: Catigory)

    fun deleteCatigory(catigoryId: Long)
}