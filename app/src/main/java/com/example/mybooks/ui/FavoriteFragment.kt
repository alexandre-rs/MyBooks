package com.example.mybooks.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mybooks.R
import com.example.mybooks.databinding.FragmentFavoriteBinding
import com.example.mybooks.helper.BookConstants
import com.example.mybooks.ui.adapter.BookAdapter
import com.example.mybooks.ui.listener.BookListener
import com.example.mybooks.viewmodel.FavoriteViewModel

class FavoriteFragment : Fragment() {

    private var _binding: FragmentFavoriteBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    private val viewModel: FavoriteViewModel by viewModels()

    private val adapter: BookAdapter = BookAdapter()


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoriteBinding.inflate(inflater, container, false)

        //Atribui o layout que diz como a recyclerView se comporta
        binding.recyclerviewBooksFavorite.layoutManager = LinearLayoutManager(context)

        //Adiciona o adapter ao recyclerview - Faz a ligação entre o adapter e a recyclerView
        binding.recyclerviewBooksFavorite.adapter = adapter

        attachListener()

        observe()
        return binding.root
    }

    private fun attachListener() {
        adapter.attachListener(object : BookListener {
            override fun onClick(id: Int) {
                val bundle = Bundle()
                bundle.putInt(BookConstants.KEY.BOOK_ID, id)
                findNavController().navigate(R.id.navigation_details, bundle)
            }

            override fun onFavorite(id: Int) {
                viewModel.toggleFavoriteStatus(id)
                viewModel.fetchFavoriteBooks()
            }

        })
    }

    override fun onResume() {
        super.onResume()
        viewModel.fetchFavoriteBooks()
    }

    private fun observe() {
        viewModel.books.observe(viewLifecycleOwner) {
            if (it.isEmpty()) {
                showNoFavoriteBooksView(true)
            } else {
                showNoFavoriteBooksView(false)
                adapter.updateBooks(it)
            }
        }
    }

    private fun showNoFavoriteBooksView(show: Boolean) {
        binding.recyclerviewBooksFavorite.visibility = if (show) View.GONE else View.VISIBLE
        binding.textviewNoBooks.visibility = if (show) View.VISIBLE else View.GONE
        binding.imageviewNoBooks.visibility = if (show) View.VISIBLE else View.GONE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}