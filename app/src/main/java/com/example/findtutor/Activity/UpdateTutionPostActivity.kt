package com.example.findtutor.Activity

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.findtutor.Class.LocationDialog
import com.example.findtutor.Class.PrefManager
import com.example.findtutor.Model.TuitionPost
import com.example.findtutor.Model.User
import com.example.findtutor.ViewModel.TuitionPostViewModel
import com.example.findtutor.databinding.ActivityUpdateTutionPostBinding
import androidx.appcompat.app.AlertDialog

class UpdateTutionPostActivity : AppCompatActivity() {

    private lateinit var binding: ActivityUpdateTutionPostBinding
    private val viewModel: TuitionPostViewModel by viewModels()

    private var division: String = ""
    private var district: String = ""
    private var thana: String = ""
    private var area: String = ""

    private var currentPost: TuitionPost? = null
    private var currentUser: User? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUpdateTutionPostBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val postId = intent.getIntExtra("post_id", 0)
        loadPostData(postId)

        binding.back.setOnClickListener { finish() }

        setSpinnerValue()

        binding.location.setOnClickListener {
            val dialog = LocationDialog(this) { div, dist, th, ar ->
                division = div
                district = dist
                thana = th
                area = ar
                binding.location.text = "$div, $dist, $th, $ar"
            }
            dialog.show()
        }

        // Observe result from ViewModel
        viewModel.addPostResult.observe(this) { message ->
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
            if (message.contains("Successfully")) {
                finish()
            }
        }

        // Update button
        binding.btnupdate.setOnClickListener {
         updatePost()
        }

        // Delete button
        binding.btndelete.setOnClickListener {
            currentPost?.let { post ->
                AlertDialog.Builder(this)
                    .setTitle("Delete Post")
                    .setMessage("Are you sure you want to delete this post?")
                    .setPositiveButton("Yes") { dialog, _ ->
                       deletePost(post)
                        dialog.dismiss()
                    }
                    .setNegativeButton("No") { dialog, _ ->
                        dialog.dismiss()
                    }
                    .create()
                    .show()
            }
        }
    }

    private fun deletePost(post: TuitionPost) {
        viewModel.deletePost(post.getPostId() ?: 0)
    }

    private fun updatePost() {
        currentPost?.let { post ->
            post.setTitle(binding.title.text.toString())
            post.setDescription(binding.largeEditText.text.toString())
            post.setBudget(binding.salary.text.toString().toDoubleOrNull() ?: 0.0)
            post.setPhone(binding.phone.text.toString())
            post.setTutorGender(binding.gender.selectedItem.toString())
            post.setCurriculumType(binding.curriculumType.selectedItem.toString())
            post.setDivision(division)
            post.setDistrict(district)
            post.setThana(thana)
            post.setArea(area)
            viewModel.updatePost(post)
        }
    }

    private fun setSpinnerValue() {
        val genderList = listOf("All", "Male", "Female")
        val genderAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, genderList)
        genderAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.gender.adapter = genderAdapter

        val curriculumList = listOf("Bengali-Medium", "Madrasa-Medium", "English-Version", "English-Cambridge")
        val curriculumAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, curriculumList)
        curriculumAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.curriculumType.adapter = curriculumAdapter
    }

    private fun loadPostData(postId: Int) {
        val postDetails = viewModel.getPostDetails(postId)
        if (postDetails != null) {
            currentPost = postDetails.first
            currentUser = postDetails.second
            updateUI()
        }
    }

    private fun updateUI() {
        currentPost?.let { post ->
            currentUser?.let { user ->
                binding.title.setText(post.getTitle())
                binding.largeEditText.setText(post.getDescription())
                binding.salary.setText(post.getBudget()?.toString() ?: "")
                binding.phone.setText(post.getPhone())

                binding.name.text = user.getFullName()
                binding.email.text = user.getEmail()

                division = post.getDivision() ?: ""
                district = post.getDistrict() ?: ""
                thana = post.getThana() ?: ""
                area = post.getArea() ?: ""
                binding.location.text = "$division, $district, $thana, $area"


            }
        }
    }
}
