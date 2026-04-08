package com.example.jarvis.network

data class SuggestRequest(
    val message: String,
    val contact: String? = null
)

data class SuggestResponse(
    val suggestions: List<String>
)