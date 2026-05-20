package com.example.findtutor.Activity

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.example.findtutor.Adapter.MessageAdapter
import com.example.findtutor.Class.PrefManager
import com.example.findtutor.R
import com.example.findtutor.ViewModel.MessageViewModel
import com.example.findtutor.databinding.ActivityMessageBinding
import kotlin.getValue
import android.text.Editable
import android.text.TextWatcher
import android.util.TypedValue
import android.view.View


class MessageActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMessageBinding
    private val viewModel: MessageViewModel by viewModels()
    private lateinit var adapter: MessageAdapter
     var receiverId : Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMessageBinding.inflate(layoutInflater)
        setContentView(binding.root)
        receiverId = intent.getIntExtra("opponent_id",0)

        binding.back.setOnClickListener { finish() }

        setUserData()
        updateReadStatus()
        setRecyclerView()
        observe()


        handelEdittext()



        binding.btnSend.setOnClickListener {
            sendMessage()
        }



        viewModel.getConversationMessages(receiverId)


    }

    private fun handelEdittext() {
        binding.edtMessage.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {

                if (!s.isNullOrEmpty()) {
                    binding.btnAttach.visibility = View.GONE
                } else {
                    binding.btnAttach.visibility = View.VISIBLE
                }
            }

            override fun afterTextChanged(s: Editable?) {}
        })



        val extraSpacingDp = 2f
        val extraSpacingPx = TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP,
            extraSpacingDp,
            resources.displayMetrics
        )

        binding.edtMessage.setLineSpacing(extraSpacingPx, 1f)

    }

    private fun updateReadStatus() {
       viewModel.updateChatList(receiverId)
    }

    private fun sendMessage() {
        val message = binding.edtMessage.text.toString().trim()
        if (message.isNotEmpty()) {
            val user = PrefManager.getUserData(this)
            viewModel.sendMessage(user!!.getUserId()!!.toInt(), receiverId, message)
            binding.edtMessage.text.clear()
        }

        binding.recyclerView.scrollToPosition(adapter.itemCount - 1)
    }


    private fun setUserData() {
        var user = viewModel.getUserById(receiverId)
        binding.name.text = user!!.getFullName()


        val profileUrl = user.getProfilePic()
        if (profileUrl!!.isNotEmpty()) {
            Glide.with(this)
                .load(profileUrl)
                .placeholder(R.drawable.ic_profile)
                .into(binding.pic)
        } else {
            binding.pic.setImageResource(R.drawable.ic_profile)
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.getConversationMessages(receiverId)
    }

    private fun observe() {
        viewModel.messagesLiveData.observe(this) { messages ->
            val user = PrefManager.getUserData(this)
            adapter = MessageAdapter(this, user!!.getUserId()!!.toInt(), messages)
            binding.recyclerView.adapter = adapter

            // সবশেষ message এ scroll
            if (messages.isNotEmpty()) {
                binding.recyclerView.scrollToPosition(messages.size - 1)
            }
        }
    }


    private fun setRecyclerView() {
        val user = PrefManager.getUserData(this)
        val layoutManager = LinearLayoutManager(this)
        layoutManager.stackFromEnd = true // newest message bottom এ দেখাবে
        binding.recyclerView.layoutManager = layoutManager

        adapter = MessageAdapter(this, user!!.getUserId()!!.toInt(), listOf())
        binding.recyclerView.adapter = adapter
    }

}