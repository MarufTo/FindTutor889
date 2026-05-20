package com.example.findtutor.Activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.findtutor.Class.ImageStorageManager
import com.example.findtutor.Class.PrefManager
import com.example.findtutor.R
import com.example.findtutor.ViewModel.ProfileViewModel
import com.example.findtutor.databinding.ActivityAddTutionPostBinding
import com.example.findtutor.databinding.ActivityNavigationBinding
import kotlin.getValue

class NavigationActivity : AppCompatActivity() {
    lateinit var binding: ActivityNavigationBinding
    private val viewModel: ProfileViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNavigationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setUserData()



        binding.myPost.setOnClickListener {
            startActivity(Intent(this@NavigationActivity, MyPostActivity::class.java))
        }

        binding.viewProfile.setOnClickListener {
            startActivity(Intent(this@NavigationActivity, ProfileActivity::class.java))
        }




        binding.logout.setOnClickListener {
            PrefManager.logout(this)

            val intent = Intent(this@NavigationActivity, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }






    }

    private fun setUserData() {
       var user = PrefManager.getUserData(this)!!
        user = viewModel.getSingleUser(user.getUserId()!!.toInt())!!

        binding.name.setText(user.getFullName())

        if(user.getProfilePic()==""){
            binding.profilePic.setImageResource(R.drawable.ic_profile)
        }else{
            ImageStorageManager.loadImageFromStorage(user.getProfilePic().toString(), binding.profilePic)
        }
    }

    override fun onResume() {
        super.onResume()
        setUserData()
    }
}