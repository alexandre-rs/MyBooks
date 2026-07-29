package com.example.mybooks.repository

import android.content.Context
import com.example.mybooks.entity.BookEntity

/**
 * O uso da palavra-chave 'object' transforma a classe automaticamente em um Singleton.
 * A inicialização é preguiçosa (lazy) e thread-safe por padrão.
 */
class BookRepository private constructor(context: Context) {
    private var database = BookDatabase.getDatabase(context).bookDAO()

    companion object {
        private lateinit var instance: BookRepository
        fun getInstance(context: Context): BookRepository {
            synchronized(this) {
                if (!::instance.isInitialized) {
                    instance = BookRepository(context)
                }
            }
            return instance
        }
    }

    // Propriedade pública que retorna uma lista APENAS LEITURA (List vs MutableList)
    // Isso impede que quem chama o repositório altere a lista diretamente (ex: books.clear())
    fun allBooks(): List<BookEntity> {
        return database.getAllBooks()
    }


    /**
     * Retorna todos os livros marcados como favoritos.
     * Uso de sintaxe de expressão para funções de uma linha.
     */

    fun getFavoriteBooks(): List<BookEntity> {
        return database.getFavoriteBooks()
    }

    fun getBookById(id: Int): BookEntity {
        return database.getBookById(id)
    }

    fun toggleFavoriteStatus(id: Int) {
        val book = getBookById(id)
        book.favorite = !book.favorite
        database.update(book)

    }

    fun deleteBook(id: Int): Boolean {
        return database.delete(getBookById(id)) > 0
    }
}