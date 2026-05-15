package com.example.namma_pustaka

data class Book(
    val title: String,
    val author: String,
    val category: String = "General",
    val imageUrl: String = "",
    val description: String = "",
    val notes: String = "",
    var isFavorite: Boolean = false
)