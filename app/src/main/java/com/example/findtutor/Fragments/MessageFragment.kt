package com.example.findtutor.Fragments

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.TypedValue
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.findtutor.Adapter.UserForMesageAdapter
import com.example.findtutor.ViewModel.MessageViewModel
import com.example.findtutor.databinding.FragmentMessageBinding


class MessageFragment : Fragment() {

    private var _binding: FragmentMessageBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: MessageViewModel
    private lateinit var adapter: UserForMesageAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentMessageBinding.inflate(inflater, container, false)

        viewModel = ViewModelProvider(this)[MessageViewModel::class.java]

        handelEdittext()
        setupRecyclerView()
        observeData()


        viewModel.getChatListForUser(binding.search.text.toString().trim())

        return binding.root
    }

    private fun setupRecyclerView() {
        adapter = UserForMesageAdapter(requireContext(),listOf())
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter
    }

    private fun observeData() {
        viewModel.postsLiveData.observe(viewLifecycleOwner) { users ->
            adapter = UserForMesageAdapter(requireContext(),users)
            binding.recyclerView.adapter = adapter
        }
    }

    private fun handelEdittext() {

        binding.search.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {

                viewModel.getChatListForUser(binding.search.text.toString().trim())

            }

            override fun afterTextChanged(s: Editable?) {}
        })


    }


    override fun onResume() {
        super.onResume()
        viewModel.getChatListForUser(binding.search.text.toString().trim())
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }


}