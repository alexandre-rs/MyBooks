package com.example.mybooks.repository

import com.example.mybooks.entity.BookEntity

/**
 * O uso da palavra-chave 'object' transforma a classe automaticamente em um Singleton.
 * A inicialização é preguiçosa (lazy) e thread-safe por padrão.
 */
object BookRepository {

    // 'private' para que ninguém fora daqui possa adicionar/remover diretamente
    private val _books = mutableListOf<BookEntity>()

    // Inicialização ocorre automaticamente na primeira vez que BookRepository é acessado
    init {
        _books.addAll(getInitialBooks())
    }

    // Propriedade pública que retorna uma lista APENAS LEITURA (List vs MutableList)
    // Isso impede que quem chama o repositório altere a lista diretamente (ex: books.clear())
    val allBooks: List<BookEntity>
        get() = _books.toList() // Retorna uma cópia defensiva

    /**
     * Retorna todos os livros marcados como favoritos.
     * Uso de sintaxe de expressão para funções de uma linha.
     */
    fun getFavoriteBooks() = _books.filter { it.favorite }

    fun getBookById(id: Int) = _books.find { it.id == id }

    fun toggleFavoriteStatus(id: Int) {
        // O operador ?.let executa o bloco apenas se o livro for encontrado (não nulo)
        _books.find { it.id == id }?.let { book ->
            book.favorite = !book.favorite
        }
    }

    fun deleteBook(id: Int): Boolean {
        // removeIf retorna true se algum elemento foi removido
        return _books.removeIf { it.id == id }
    }

    // A lista de dados foi movida para baixo ou poderia estar em um arquivo separado
    // para não poluir a leitura da lógica da classe.
    private fun getInitialBooks() = listOf(
        BookEntity(1, "To Kill a Mockingbird", "Harper Lee", true, "Ficção"),
        BookEntity(2, "Dom Casmurro", "Machado de Assis", false, "Romance"),
        BookEntity(3, "O Hobbit", "J.R.R. Tolkien", true, "Fantasia"),
        BookEntity(4, "Cem Anos de Solidão", "Gabriel García Márquez", false, "Romance"),
        BookEntity(5, "O Pequeno Príncipe", "Antoine de Saint-Exupéry", false, "Fantasia"),
        BookEntity(6, "Crime e Castigo", "Fiódor Dostoiévski", false, "Ficção policial"),
        BookEntity(7, "Frankenstein", "Mary Shelley", false, "Terror"),
        BookEntity(8, "Harry Potter e a Pedra Filosofal", "J.K. Rowling", false, "Fantasia"),
        BookEntity(9, "Neuromancer", "William Gibson", false, "Cyberpunk"),
        BookEntity(10, "Senhor dos Anéis", "J.R.R. Tolkien", false, "Fantasia"),
        BookEntity(11, "Drácula", "Bram Stoker", false, "Terror"),
        BookEntity(12, "Orgulho e Preconceito", "Jane Austen", false, "Romance"),
        BookEntity(13, "Harry Potter e a Câmara Secreta", "J.K. Rowling", false, "Fantasia"),
        BookEntity(14, "As Crônicas de Nárnia", "C.S. Lewis", false, "Fantasia"),
        BookEntity(15, "O Código Da Vinci", "Dan Brown", false, "Mistério"),
        BookEntity(16, "It: A Coisa", "Stephen King", false, "Terror"),
        BookEntity(17, "Moby Dick", "Herman Melville", true, "Aventura"),
        BookEntity(18, "O Nome do Vento", "Patrick Rothfuss", true, "Fantasia"),
        BookEntity(19, "O Conde de Monte Cristo", "Alexandre Dumas", true, "Aventura"),
        BookEntity(20, "Os Miseráveis", "Victor Hugo", false, "Romance")
    )
}