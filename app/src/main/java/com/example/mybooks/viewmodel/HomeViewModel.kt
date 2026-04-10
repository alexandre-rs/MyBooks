package com.example.mybooks.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.mybooks.entity.BookEntity
import com.example.mybooks.repository.BookRepository

class HomeViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = BookRepository.getInstance(application.applicationContext)
    private val _books = MutableLiveData<List<BookEntity>>()

    val books: LiveData<List<BookEntity>> = _books

    fun fetchAllBooks() {
        _books.value = repository.allBooks()
    }

    fun toggleFavoriteStatus(bookId: Int) {
        repository.toggleFavoriteStatus(bookId)
    }
}