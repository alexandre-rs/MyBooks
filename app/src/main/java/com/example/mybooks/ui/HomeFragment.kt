package com.example.mybooks.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mybooks.databinding.FragmentHomeBinding
import com.example.mybooks.ui.adapter.BookAdapter
import com.example.mybooks.viewmodel.HomeViewModel

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by viewModels()

    private val adapter: BookAdapter = BookAdapter()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)

        //Atribui o layout que diz como a recyclerView se comporta
        binding.recyclerviewBooks.layoutManager = LinearLayoutManager(context)

        //Adiciona o adapter ao recyclerview - Faz a ligação entre o adapter e a recyclerView
        binding.recyclerviewBooks.adapter = adapter

        observe()

        return binding.root
    }

    override fun onResume() {
        super.onResume()
        viewModel.fetchAllBooks()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun observe() {
        viewModel.books.observe(viewLifecycleOwner) {
            adapter.updateBooks(it)
        }
    }
}