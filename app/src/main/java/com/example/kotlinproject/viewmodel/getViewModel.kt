package com.example.kotlinproject.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kotlinproject.Utilits.Resource
import com.example.kotlinproject.model.GetPostResponse
import com.example.kotlinproject.repositiry.AuthRepository

import kotlinx.coroutines.launch

class PostViewModel(private val repository: AuthRepository) : ViewModel() {

    private val _postResult = MutableLiveData<Resource<GetPostResponse>>()
    val postResult: LiveData<Resource<GetPostResponse>> = _postResult

    fun getPost(id: Int) {
        viewModelScope.launch {
            _postResult.postValue(Resource.Loading())
            try {
                val response = repository.getPost(id)
                _postResult.postValue(Resource.Success(response))
            } catch (e: Exception) {
                _postResult.postValue(Resource.Error(e.localizedMessage ?: "Something went wrong"))
            }
        }
    }
}
