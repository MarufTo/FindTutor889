package com.example.findtutor.Activity

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.findtutor.Adapter.TuitionPostAdapter
import com.example.findtutor.Adapter.TuitionPostAdapter2
import com.example.findtutor.Model.TuitionPost
import com.example.findtutor.ViewModel.TuitionPostViewModel
import com.example.findtutor.databinding.ActivityMyPostBinding

class MyPostActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMyPostBinding
    private val viewModel: TuitionPostViewModel by viewModels()
    private lateinit var adapter: TuitionPostAdapter2

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMyPostBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setRecyclerview()
        observe()

        binding.back.setOnClickListener { finish() }

        binding.fabAddPost.setOnClickListener{
            startActivity(Intent(this@MyPostActivity, AddTutionPostActivity::class.java))
        }

        viewModel.loadPostById()
    }

    private fun observe() {

        viewModel.postsLiveData.observe(this) { posts ->
            adapter = TuitionPostAdapter2(this,posts)
            binding.recyclerView.adapter = adapter
        }

    }

    private fun setRecyclerview() {
        adapter = TuitionPostAdapter2(this,listOf())
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    override fun onResume() {
        super.onResume()
        viewModel.loadPostById()
    }
}
