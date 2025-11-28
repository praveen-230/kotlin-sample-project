package com.example.kotlinproject

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText

import android.widget.ProgressBar
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.kotlinproject.Utilits.Resource
import com.example.kotlinproject.databinding.ActivityMain2Binding
import com.example.kotlinproject.databinding.ActivityMainBinding
import com.example.kotlinproject.repositiry.AuthRepository

import com.example.kotlinproject.viewmodel.LoginViewModel
import com.example.kotlinproject.viewmodel.PostViewModel

class MainActivity2 : AppCompatActivity() {
    private lateinit var binding: ActivityMain2Binding
    private val viewModel by lazy {
      //  LoginViewModel(AuthRepository())
        PostViewModel(AuthRepository())

    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)
        binding = ActivityMain2Binding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val email = binding.edtEmail.text.toString()
            val password = binding.edtPassword.text.toString()
//            viewModel.login(email, password)
            viewModel.getPost(1)
        }

        viewModel.postResult.observe(this) {
            result ->
            when (result) {
                is Resource.Loading -> {
                    binding.progressBar.visibility = android.view.View.VISIBLE
                }
                is Resource.Success -> {
                    binding.progressBar.visibility = android.view.View.GONE
                    Toast.makeText(this, "Login Success: ${result.data?.title}", Toast.LENGTH_SHORT).show()
                    // Navigate to next activity
                    val intent =  Intent(this, MainActivity3::class.java)
                    Toast.makeText(this, "Navigating to MainActivity3", Toast.LENGTH_SHORT).show()
                    startActivity(intent)
                }
                is Resource.Error -> {
                    binding.progressBar.visibility = android.view.View.GONE
                    Toast.makeText(this, "Error: ${result.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}