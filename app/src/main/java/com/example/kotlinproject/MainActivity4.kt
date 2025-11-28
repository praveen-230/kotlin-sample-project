package com.example.kotlinproject

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.kotlinproject.databinding.ActivityMain3Binding
import com.example.kotlinproject.databinding.ActivityMain4Binding

class MainActivity4 : AppCompatActivity() {

    private  lateinit var binding: ActivityMain4Binding;
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main4)

        binding = ActivityMain4Binding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.textVieww.setText("This is Main Activity 4");
    }
}