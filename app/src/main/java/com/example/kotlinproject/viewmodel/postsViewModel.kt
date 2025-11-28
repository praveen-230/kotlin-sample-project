package com.example.kotlinproject.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope


import androidx.lifecycle.*
import com.example.kotlinproject.Utilits.Resource


import com.example.kotlinproject.model.PostsResponseItem
import com.example.kotlinproject.repositiry.AuthRepository

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class PostViewModels(private val repository: AuthRepository) : ViewModel() {




    private val _posts = MutableLiveData<Resource<List<PostsResponseItem>>>()
    val posts: LiveData<Resource<List<PostsResponseItem>>> = _posts

    fun fetchPosts() {
        viewModelScope.launch {
            _posts.postValue(Resource.Loading())

            try {
                val response = repository.getPosts()  // THIS RETURNS List<PostsResponseItem>
                _posts.postValue(Resource.Success(response))

            } catch (e: Exception) {
                _posts.postValue(Resource.Error(e.localizedMessage ?: "Something went wrong"))
            }
        }
    }
}
