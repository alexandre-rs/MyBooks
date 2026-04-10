package com.example.mybooks.repository

import android.content.ContentValues
import android.content.Context
import com.example.mybooks.entity.BookEntity
import com.example.mybooks.helper.DataBaseConstants

/**
 * O uso da palavra-chave 'object' transforma a classe automaticamente em um Singleton.
 * A inicialização é preguiçosa (lazy) e thread-safe por padrão.
 */
class BookRepository private constructor(context: Context) {

    // 'private' para que ninguém fora daqui possa adicionar/remover diretamente
    private val _books = mutableListOf<BookEntity>()

    private var database = BookDataBaseHelper(context)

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
        val db = database.readableDatabase
        val favoriteBooks = mutableListOf<BookEntity>()
        val cursor = db.rawQuery("SELECT * FROM ${DataBaseConstants.BOOK.TABLE_NAME}", null)
        while (cursor.moveToNext()) {
            val id = cursor.getInt(cursor.getColumnIndexOrThrow(DataBaseConstants.BOOK.COLUMNS.ID))
            val title =
                cursor.getString(cursor.getColumnIndexOrThrow(DataBaseConstants.BOOK.COLUMNS.TITLE))
            val author =
                cursor.getString(cursor.getColumnIndexOrThrow(DataBaseConstants.BOOK.COLUMNS.AUTHOR))
            val fav =
                cursor.getInt(cursor.getColumnIndexOrThrow(DataBaseConstants.BOOK.COLUMNS.FAVORITE)) == 1
            val genre =
                cursor.getString(cursor.getColumnIndexOrThrow(DataBaseConstants.BOOK.COLUMNS.GENRE))
            // Adiciona o livro à lista de favoritos
            favoriteBooks.add(BookEntity(id, title, author, fav, genre))
        }
        cursor.close()
        db.close()
        return favoriteBooks
    }


    /**
     * Retorna todos os livros marcados como favoritos.
     * Uso de sintaxe de expressão para funções de uma linha.
     */

    fun getFavoriteBooks(): List<BookEntity> {
        val db = database.readableDatabase
        val books = mutableListOf<BookEntity>()
        val cursor = db.query(
            DataBaseConstants.BOOK.TABLE_NAME,
            null,
            "${DataBaseConstants.BOOK.COLUMNS.FAVORITE} = ?",
            arrayOf("1"),
            null,
            null,
            null
        )
        while (cursor.moveToNext()) {
            val id = cursor.getInt(cursor.getColumnIndexOrThrow(DataBaseConstants.BOOK.COLUMNS.ID))
            val title =
                cursor.getString(cursor.getColumnIndexOrThrow(DataBaseConstants.BOOK.COLUMNS.TITLE))
            val author =
                cursor.getString(cursor.getColumnIndexOrThrow(DataBaseConstants.BOOK.COLUMNS.AUTHOR))
            val fav =
                cursor.getInt(cursor.getColumnIndexOrThrow(DataBaseConstants.BOOK.COLUMNS.FAVORITE)) == 1
            val genre =
                cursor.getString(cursor.getColumnIndexOrThrow(DataBaseConstants.BOOK.COLUMNS.GENRE))
            // Adiciona o livro à lista de favoritos
            books.add(BookEntity(id, title, author, fav, genre))
        }
        cursor.close()
        db.close()
        return books
    }

    fun getBookById(id: Int): BookEntity? {
        val db = database.readableDatabase
        val cursor = db.query(
            DataBaseConstants.BOOK.TABLE_NAME,
            null, //Select all collums
            "${DataBaseConstants.BOOK.COLUMNS.ID} = ?",
            arrayOf(id.toString()),
            null,
            null,
            null
        )
        var book: BookEntity? = null
        if (cursor.moveToNext()) {
            val title =
                cursor.getString(cursor.getColumnIndexOrThrow(DataBaseConstants.BOOK.COLUMNS.TITLE))
            val author =
                cursor.getString(cursor.getColumnIndexOrThrow(DataBaseConstants.BOOK.COLUMNS.AUTHOR))
            val fav =
                cursor.getInt(cursor.getColumnIndexOrThrow(DataBaseConstants.BOOK.COLUMNS.FAVORITE)) == 1
            val genre =
                cursor.getString(cursor.getColumnIndexOrThrow(DataBaseConstants.BOOK.COLUMNS.GENRE))
            book = BookEntity(id, title, author, fav, genre)
        }
        cursor.close()
        db.close()
        return book
    }

    fun toggleFavoriteStatus(id: Int) {
        val book = getBookById(id)
        val newFavoriteStatus = if (book?.favorite ?: false) 0 else 1
        val db = database.readableDatabase
        val values = ContentValues().apply {
            put(DataBaseConstants.BOOK.COLUMNS.FAVORITE, newFavoriteStatus)
        }
        db.update(
            DataBaseConstants.BOOK.TABLE_NAME,
            values,
            "${DataBaseConstants.BOOK.COLUMNS.ID} = ?",
            arrayOf(id.toString())
        )
        db.close()

    }

    fun deleteBook(id: Int): Boolean {
        val db = database.readableDatabase
        val rowsDeleted = db.delete(
            DataBaseConstants.BOOK.TABLE_NAME,
            "${DataBaseConstants.BOOK.COLUMNS.ID} = ?",
            arrayOf(id.toString())
        )
        // removeIf retorna true se algum elemento foi removido
        return rowsDeleted > 0
    }
}