package com.example.borisov_b2_v2

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val currentContainer = supportFragmentManager.findFragmentById(R.id.container)
        if (currentContainer == null){
            supportFragmentManager.beginTransaction().add(R.id.container, FirstFragment()).commit()
        }
    }
}