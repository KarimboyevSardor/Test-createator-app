package com.sardor.testcreateator.models

import android.os.Parcel
import android.os.Parcelable

data class Tests(
    var id: Long = 0,
    var question: String = "",
    var a: String = "",
    var b: String = "",
    var c: String = "",
    var d: String = "",
    var correct_answer: String = "",
    var testId: Long = 0
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readLong(),
        parcel.readString().toString(),
        parcel.readString().toString(),
        parcel.readString().toString(),
        parcel.readString().toString(),
        parcel.readString().toString(),
        parcel.readString().toString(),
        parcel.readLong()
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeLong(id)
        parcel.writeString(question)
        parcel.writeString(a)
        parcel.writeString(b)
        parcel.writeString(c)
        parcel.writeString(d)
        parcel.writeString(correct_answer)
        parcel.writeLong(testId)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<Tests> {
        override fun createFromParcel(parcel: Parcel): Tests {
            return Tests(parcel)
        }

        override fun newArray(size: Int): Array<Tests?> {
            return arrayOfNulls(size)
        }
    }
}
