package com.example.findtutor.Activity

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.findtutor.Adapter.TuitionPostAdapter
import com.example.findtutor.Class.DateTimeHelper
import com.example.findtutor.Class.PrefManager
import com.example.findtutor.Model.TuitionPost
import com.example.findtutor.Model.User
import com.example.findtutor.R
import com.example.findtutor.ViewModel.TuitionPostViewModel
import com.example.findtutor.databinding.ActivityPostDetailsBinding
import kotlin.getValue

class PostDetailsActivity : AppCompatActivity() {
    lateinit var binding: ActivityPostDetailsBinding
    private val viewModel: TuitionPostViewModel by viewModels()
    private lateinit var adapter: TuitionPostAdapter
    lateinit var post : TuitionPost
    lateinit var user: User


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPostDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setPostData()
        contactButtonHideForSelf()
        setRecyclerview()
        observe()

        binding.back.setOnClickListener {
            finish()
        }

        binding.btnCall.setOnClickListener {
            makeCall()
        }

        binding.btnMessage.setOnClickListener {
            var intent = Intent(this@PostDetailsActivity, MessageActivity::class.java)
            intent.putExtra("opponent_id", user.getUserId())
            startActivity(intent)
        }

        viewModel.loadSimilarPost(post)

    }

    private fun observe() {
        viewModel.postsLiveData.observe(this) { posts ->
            adapter = TuitionPostAdapter(this,posts)
            binding.recyclerView.adapter = adapter
        }

    }

    private fun setRecyclerview() {
        adapter = TuitionPostAdapter(this,listOf())
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }


    private fun contactButtonHideForSelf() {
       var mySelf = PrefManager.getUserData(this)
        if(mySelf!!.getUserId()==user.getUserId()){
            binding.bottomButtons.visibility  = View.GONE
        }
    }

    private fun makeCall() {
        val intent = Intent(Intent.ACTION_DIAL)
        intent.data = Uri.parse("tel:${post.getPhone()}")
        startActivity(intent)
    }


    private fun setPostData(){
        var postId = intent.getIntExtra("post_id",0)
        val postDetails = viewModel.getPostDetails(postId)
        if (postDetails != null) {
            post = postDetails.first
            user = postDetails.second
            var dateTime = DateTimeHelper.formatPostDateTime(post.getCreatedAt())

            binding.tvPosted.text = "Posted on ${dateTime} by ${user.getFullName()}"
            binding.tvTitle.text = post.getTitle()
            binding.tvDes.text = post.getDescription()
            binding.tvGender.text = post.getTutorGender()
            binding.tvCurriculumType.text = post.getCurriculumType()
            binding.tvPrice.text = "TK ${post.getBudget()}"
            binding.tvLocation.text = post.getArea() + ", "+ post.getThana() +", "+ post.getDistrict() +", "+ post.getDivision()

        }


    }

    override fun onResume() {
        super.onResume()
        viewModel.loadSimilarPost(post)
    }
}