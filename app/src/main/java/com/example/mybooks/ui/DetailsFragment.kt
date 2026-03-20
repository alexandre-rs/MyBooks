package com.example.mybooks.ui

import androidx.fragment.app.viewModels
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.mybooks.R
import com.example.mybooks.databinding.FragmentDetailsBinding
import com.example.mybooks.helper.BookConstants
import com.example.mybooks.viewmodel.DetailsViewModel

class DetailsFragment : Fragment() {

    private var _binding: FragmentDetailsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DetailsViewModel by viewModels()
    private var bookId = 0


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailsBinding.inflate(inflater, container, false)
        bookId = arguments?.getInt(BookConstants.KEY.BOOK_ID) ?: 0
        viewModel.getBook(bookId)
        setListners()
        setObservers()
        return binding.root
    }

    private fun setListners() {
        binding.imageviewBack.setOnClickListener {
            requireActivity().supportFragmentManager.popBackStack()
        }
        binding.checkboxFavorite.setOnClickListener { handleFavorite() }
    }

    private fun handleFavorite() {
        viewModel.toggleFavoriteStatus(bookId)
    }

    private fun setObservers() {
        viewModel.book.observe(viewLifecycleOwner) {
            if (it != null) {
                binding.textviewTitle.text = it.title
                binding.textviewAuthorValue.text = it.author
                binding.textviewGenreValue.text = it.genre
                binding.checkboxFavorite.isChecked = it.favorite
                setGenreBackground(it.genre)
            }
        }
    }

    private fun setGenreBackground(genre: String) {
        when (genre) {
            "Terror" -> binding.textviewGenreValue.setBackgroundResource(R.drawable.rounded_label_red)
            "Fantasia" -> binding.textviewGenreValue.setBackgroundResource(R.drawable.rounded_label_fantasy)
            else -> binding.textviewGenreValue.setBackgroundResource(R.drawable.rounded_label_teal)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}