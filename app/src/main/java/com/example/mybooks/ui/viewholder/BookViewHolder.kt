package com.example.mybooks.ui.viewholder

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.example.mybooks.R
import com.example.mybooks.databinding.ItemBookBinding
import com.example.mybooks.entity.BookEntity
import com.example.mybooks.ui.listener.BookListener

class BookViewHolder(private val item: ItemBookBinding, private val listener: BookListener) : RecyclerView.ViewHolder(item.root) {
    fun bind(book: BookEntity) {
        item.textviewTitle.text = book.title
        item.textviewGenre.text = book.genre
        item.textviewAuthor.text = book.author
        item.textviewTitle.setOnClickListener { listener.onClick(book.id) }
        item.imageviewFavorite.setOnClickListener { listener.onFavorite(book.id) }
        setGenreBackground(book.genre)
        updateFavoriteIcon(book.favorite)
    }

    private fun setGenreBackground(genre: String) {
        when (genre) {
            "Terror" -> item.textviewGenre.setBackgroundResource(R.drawable.rounded_label_red)
            "Fantasia" -> item.textviewGenre.setBackgroundResource(R.drawable.rounded_label_fantasy)
            else -> item.textviewGenre.setBackgroundResource(R.drawable.rounded_label_teal)
        }
    }

    private fun updateFavoriteIcon(favorite: Boolean) {
        val favoriteIcon = if (favorite) R.drawable.ic_favorite else R.drawable.ic_favorite_empty
        item.imageviewFavorite.setImageResource(favoriteIcon)
    }
}