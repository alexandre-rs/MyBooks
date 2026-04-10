package com.example.mybooks.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.mybooks.entity.BookEntity
import com.example.mybooks.repository.BookRepository

class FavoriteViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = BookRepository.getInstance(application.applicationContext)
    private val _books = MutableLiveData<List<BookEntity>>()

    val books: LiveData<List<BookEntity>> = _books

    fun fetchFavoriteBooks() {
        _books.value = repository.getFavoriteBooks()
    }

    fun toggleFavoriteStatus(bookId: Int) {
        repository.toggleFavoriteStatus(bookId)
    }
}