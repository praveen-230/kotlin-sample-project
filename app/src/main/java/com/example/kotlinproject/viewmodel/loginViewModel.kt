package com.example.kotlinproject.viewmodel




import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.LiveData
import com.example.kotlinproject.Utilits.Resource
import com.example.kotlinproject.model.LoginResponse

import com.example.kotlinproject.repositiry.AuthRepository

import kotlinx.coroutines.launch

class LoginViewModel(private val repository: AuthRepository) : ViewModel() {

    private val _loginResult = MutableLiveData<Resource<LoginResponse>>()
    val loginResult: LiveData<Resource<LoginResponse>> = _loginResult

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _loginResult.postValue(Resource.Loading())
            try {
                val response = repository.loginUser(email, password)
                _loginResult.postValue(Resource.Success(response))
            } catch (e: Exception) {
                _loginResult.postValue(Resource.Error(e.localizedMessage ?: "Error Occurred"))
            }
        }
    }
}
