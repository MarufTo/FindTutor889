package com.example.findtutor

import android.graphics.Color
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.findtutor.Fragments.HomeFragment
import com.example.findtutor.Fragments.LikesFragment
import com.example.findtutor.Fragments.MessageFragment
import com.example.findtutor.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)




        // Default selection
        selectTab("home")

        // Click Listeners
        binding.itemHome.setOnClickListener {
            replaceFragment(HomeFragment())
            selectTab("home")
        }
        binding.itemLikes.setOnClickListener {
            replaceFragment(LikesFragment())
            selectTab("likes")
        }
        binding.itemMessage.setOnClickListener {
            replaceFragment(MessageFragment())
            selectTab("message")
        }

        // Load default fragment
        if (savedInstanceState == null) {
            replaceFragment(HomeFragment())
        }
    }

    private fun selectTab(tab: String) {
        // Reset all
        resetTabs()

        when(tab) {
            "home" -> {
                binding.iconHome.setImageResource(R.drawable.ic_home_color)
                binding.textHome.visibility = View.VISIBLE
                binding.itemHome.setBackgroundResource(R.drawable.bg_blank)
            }
            "likes" -> {
                binding.iconLikes.setImageResource(R.drawable.ic_like_color)
                binding.textLikes.visibility = View.VISIBLE
                binding.itemLikes.setBackgroundResource(R.drawable.bg_blank)
            }
            "message" -> {
                binding.iconMessage.setImageResource(R.drawable.ic_message_color)
                binding.textMessage.visibility = View.VISIBLE
                binding.itemMessage.setBackgroundResource(R.drawable.bg_blank)
            }
        }
    }

    private fun resetTabs() {
        // Reset icons
        binding.iconHome.setImageResource(R.drawable.ic_home_black)
        binding.iconLikes.setImageResource(R.drawable.ic_like_black)
        binding.iconMessage.setImageResource(R.drawable.ic_message_black)

        // Hide texts
        binding.textHome.visibility = View.GONE
        binding.textLikes.visibility = View.GONE
        binding.textMessage.visibility = View.GONE

        // Reset backgrounds
        binding.itemHome.background = null
        binding.itemLikes.background = null
        binding.itemMessage.background = null
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}
