package com.sardor.testcreateator

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.sardor.testcreateator.ui.Main

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        supportFragmentManager.beginTransaction()
            .add(R.id.fragment_container_view, Main())
            .commit()
    }
}