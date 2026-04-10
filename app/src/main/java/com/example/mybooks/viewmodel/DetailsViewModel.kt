package com.example.mybooks.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.mybooks.entity.BookEntity
import com.example.mybooks.repository.BookRepository

class DetailsViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = BookRepository.getInstance(application.applicationContext)
    private val _book = MutableLiveData<BookEntity>()
    val book: LiveData<BookEntity> = _book

    private val _bookDeleted = MutableLiveData<Boolean>()
    val bookDeleted: LiveData<Boolean> = _bookDeleted

    fun getBook(bookId: Int) {
        _book.value = repository.getBookById(bookId)
    }

    fun deleteBook(bookId: Int) {
        _bookDeleted.value = repository.deleteBook(bookId)
    }

    fun toggleFavoriteStatus(bookId: Int) {
        repository.toggleFavoriteStatus(bookId)
    }

}