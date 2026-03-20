package com.example.mybooks.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.mybooks.entity.BookEntity
import com.example.mybooks.repository.BookRepository

class DetailsViewModel : ViewModel() {
    private val repository = BookRepository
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