package com.sardor.testcreateator.database

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.util.Log
import com.sardor.testcreateator.models.Catigory
import com.sardor.testcreateator.models.Tests

class MyDatabase(val context: Context) : SQLiteOpenHelper(context, DB_NAME, null, DB_VERSION), DbService{
    private val TAG = "MYDATABASE"
    companion object {
        const val DB_NAME = "tests"
        const val DB_VERSION = 1
        const val TEST_TABLE = "test_table"
        const val ID = "id"
        const val QUESTION = "question"
        const val A = "a"
        const val B = "b"
        const val C = "c"
        const val D = "d"
        const val CORRECT_ANSWER = "correct_answer"
        const val TEST_ID = "test_id"
        const val CATIGORY_TABLE = "catigory_table"
        const val NAME = "name"
        const val TEST_COUNT = "test_count"
    }

    override fun onCreate(db: SQLiteDatabase?) {
        val test = "create table $TEST_TABLE($ID integer primary key autoincrement, $QUESTION text not null," +
                " $A text not null, $B text not null, $C text not null, $D text, $CORRECT_ANSWER text not null, " +
                "$TEST_ID integer not null)"
        val catigory = "create table $CATIGORY_TABLE($ID integer primary key autoincrement, $NAME text not null, " +
                "$TEST_COUNT integer not null)"
        db?.execSQL(catigory)
        db?.execSQL(test)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {}

    override fun getTests(): MutableList<Tests> {
        val tests: MutableList<Tests> = mutableListOf()
        val db = this.readableDatabase
        val cursor: Cursor = db.rawQuery("select * from $TEST_TABLE",null)
        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getLong(0)
                val question = cursor.getString(1)
                val a = cursor.getString(2)
                val b = cursor.getString(3)
                val c = cursor.getString(4)
                val d = cursor.getString(5)
                val correctAnswer = cursor.getString(6)
                val testId = cursor.getLong(7)
                val test = Tests(id, question, a, b, c, d, correctAnswer, testId)
                tests.add(test)
            } while (cursor.moveToNext())
        }
        return tests
    }

    override fun getTestId(testId: Long): MutableList<Tests> {
        val tests: MutableList<Tests> = mutableListOf()
        val db = this.readableDatabase
        val cursor: Cursor = db.rawQuery("select * from test where $TEST_ID = $testId",null)
        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getLong(0)
                val question = cursor.getString(1)
                val a = cursor.getString(2)
                val b = cursor.getString(3)
                val c = cursor.getString(4)
                val d = cursor.getString(5)
                val correctAnswer = cursor.getString(6)
                val testId = cursor.getLong(7)
                val test = Tests(id, question, a, b, c, d, correctAnswer, testId)
                tests.add(test)
            } while (cursor.moveToNext())
        }
        return tests
    }

    override fun setTest(test: Tests) {
        val db = this.writableDatabase
        val contentValues = ContentValues()
        contentValues.put(QUESTION, test.question)
        contentValues.put(A, test.a)
        contentValues.put(B, test.b)
        contentValues.put(C, test.c)
        contentValues.put(D, test.d)
        contentValues.put(CORRECT_ANSWER, test.correct_answer)
        contentValues.put(TEST_ID, test.testId)
        db.insert(TEST_TABLE, null, contentValues)
        Log.d(TAG, "setTest: qoshildi")
    }

    override fun editTest(test: Tests) {
        val db = this.writableDatabase
        val contentValues = ContentValues()
        contentValues.put(QUESTION, test.question)
        contentValues.put(A, test.a)
        contentValues.put(B, test.b)
        contentValues.put(C, test.c)
        contentValues.put(D, test.d)
        contentValues.put(CORRECT_ANSWER, test.correct_answer)
        contentValues.put(TEST_ID, test.testId)
        db.update(TEST_TABLE, contentValues, "$ID = ?", arrayOf(test.id.toString()))
    }

    override fun deleteTest(testId: Long) {
        this.writableDatabase.delete(TEST_TABLE, "$TEST_ID = ?", arrayOf(testId.toString()))
    }

    override fun getCatigory(): MutableList<Catigory> {
        val catigorys: MutableList<Catigory> = mutableListOf()
        val db = this.readableDatabase
        val cursor: Cursor = db.rawQuery("select * from $CATIGORY_TABLE", null)
        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getLong(0)
                val name = cursor.getString(1)
                val testCount = cursor.getLong(2)
                val catigory = Catigory(id, name, testCount)
                catigorys.add(catigory)
            } while (cursor.moveToNext())
        }
        return catigorys
    }

    override fun setCatigory(catigory: Catigory): Catigory {
        val db = this.writableDatabase
        val contentValues = ContentValues()
        contentValues.put(NAME, catigory.name)
        contentValues.put(TEST_COUNT, catigory.testCount)
        db.insert(CATIGORY_TABLE, null, contentValues)
        val catigorys = getCatigory()
        return catigorys[catigorys.size - 1]
    }

    override fun editCatigory(catigory: Catigory) {
        val db = this.writableDatabase
        val contentValues = ContentValues()
        contentValues.put(NAME, catigory.name)
        contentValues.put(TEST_COUNT, catigory.testCount)
        db.update(CATIGORY_TABLE, contentValues, "$ID = ?", arrayOf(catigory.id.toString()))
    }

    override fun deleteCatigory(catigoryId: Long) {
        this.writableDatabase.delete(CATIGORY_TABLE, "$ID = ?", arrayOf(catigoryId.toString()))
        deleteTest(catigoryId)
    }
}