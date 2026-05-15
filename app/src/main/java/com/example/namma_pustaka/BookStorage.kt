package com.example.namma_pustaka

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object BookStorage {

    private const val PREF_NAME = "book_prefs"
    private const val KEY_BOOKS = "books"

    fun saveBooks(context: Context, books: List<Book>) {
        val sharedPref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val json = Gson().toJson(books)
        sharedPref.edit().putString(KEY_BOOKS, json).apply()
    }

    fun loadBooks(context: Context): MutableList<Book> {
        val sharedPref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val json = sharedPref.getString(KEY_BOOKS, null)

        if (json.isNullOrEmpty()) {
            return mutableListOf()
        }

        val type = object : TypeToken<MutableList<Book>>() {}.type
        return Gson().fromJson(json, type)
    }
}