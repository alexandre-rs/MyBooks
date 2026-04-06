package com.example.mybooks.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.mybooks.entity.BookEntity
import com.example.mybooks.repository.BookRepository

class FavoriteViewModel : ViewModel() {

    private val repository = BookRepository
    private val _books = MutableLiveData<List<BookEntity>>()

    val books: LiveData<List<BookEntity>> = _books

    fun fetchFavoriteBooks() {
        _books.value = repository.getFavoriteBooks()
    }

    fun toggleFavoriteStatus(bookId: Int) {
        repository.toggleFavoriteStatus(bookId)
    }
}