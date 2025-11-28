package com.example.kotlinproject

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.kotlinproject.Utilits.Resource
import com.example.kotlinproject.adapterr.PostsAdapter
import com.example.kotlinproject.databinding.ActivityMain2Binding
import com.example.kotlinproject.databinding.ActivityMain3Binding
import com.example.kotlinproject.databinding.ActivityMainBinding
import com.example.kotlinproject.databinding.ActivityMainBinding.*
import com.example.kotlinproject.repositiry.AuthRepository
import com.example.kotlinproject.viewmodel.PostViewModel
import com.example.kotlinproject.viewmodel.PostViewModels

class MainActivity3 : AppCompatActivity() {

    private lateinit var binding: ActivityMain3Binding

//    private val viewModel: PostViewModels by viewModels()
private val viewModel by lazy {
    //  LoginViewModel(AuthRepository())
    PostViewModels(AuthRepository())

}

    private val adapter = PostsAdapter(emptyList())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMain3Binding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        observeData()
        viewModel.fetchPosts()
    }

    private fun observeData() {
        viewModel.posts.observe(this) { resource ->
            when (resource) {

                is Resource.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                }

                is Resource.Success -> {
                    binding.progressBar.visibility = View.GONE
                    adapter.updateData(resource.data ?: emptyList())
                }

                is Resource.Error -> {
                    binding.progressBar.visibility = View.GONE
                    Toast.makeText(this, resource.message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
