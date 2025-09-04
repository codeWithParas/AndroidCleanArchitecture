package com.xyz.androidcleanarchitecture.store.presentation.util

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModel
import com.loc.androidarchitecturesample.R

class Test {
}

// Shared ViewModel
class SharedViewModel : ViewModel() {
    var data: String = ""
}

// First Activity
class MainActivity : AppCompatActivity() {
    private val sharedViewModel: SharedViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_main)

        // Access and modify the shared data
        sharedViewModel.data = "Hello from MainActivity"

        // Start the second activity
        // ...
    }
}

// Second Activity
class SecondActivity : AppCompatActivity() {
    private val sharedViewModel: SharedViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_second)// Access the shared data
        val data = sharedViewModel.data
        // ...
    }
}