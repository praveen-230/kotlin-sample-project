package com.example.kotlinproject.apiInterface

import com.example.kotlinproject.model.GetPostResponse
import com.example.kotlinproject.model.LoginResponse
import com.example.kotlinproject.model.PostsResponse
import com.example.kotlinproject.model.PostsResponseItem
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {

    @FormUrlEncoded
    @POST("login")
    suspend fun loginUser(
        @Field("email") email: String,
        @Field("password") password: String
    ): LoginResponse

    @GET("posts/{id}")
    suspend fun getPost(@Path("id") id: Int): GetPostResponse

    @GET("posts")
    suspend fun getPosts(): List<PostsResponseItem>

}
