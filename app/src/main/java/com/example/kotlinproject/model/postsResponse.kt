package com.example.kotlinproject.model

data class PostsResponse(
	val postsResponse: List<PostsResponseItem?>? = null
)

data class PostsResponseItem(
	val id: Int? = null,
	val title: String? = null,
	val body: String? = null,
	val userId: Int? = null
)

