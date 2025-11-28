package com.example.kotlinproject.repositiry


import com.example.kotlinproject.model.PostsResponse
import com.example.kotlinproject.model.PostsResponseItem
import com.example.kotlinproject.server.RetrofitClient

class AuthRepository {
    suspend fun loginUser(email: String, password: String) =
        RetrofitClient.apiService.loginUser(email, password)

    suspend fun getPost(id: Int) =
        // Call the API using Retrofit
        RetrofitClient.apiService.getPost(id)

    suspend fun getPosts()  =
        RetrofitClient.apiService.getPosts()


}
