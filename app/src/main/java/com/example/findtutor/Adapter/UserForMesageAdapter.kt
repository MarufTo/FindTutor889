package com.example.findtutor.Adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.findtutor.Activity.MessageActivity
import com.example.findtutor.Activity.TestActivity
import com.example.findtutor.Class.DateTimeHelper
import com.example.findtutor.ModelForList.UserMessage
import com.example.findtutor.R

class UserForMesageAdapter(
    private val context: Context,
    private val users: List<UserMessage>
) : RecyclerView.Adapter<UserForMesageAdapter.User2ViewHolder>() {

    class User2ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val profilePic: ImageView = itemView.findViewById(R.id.pic)
        val userName: TextView = itemView.findViewById(R.id.name)
        val lastMessage: TextView = itemView.findViewById(R.id.lastMessage)
        val time: TextView = itemView.findViewById(R.id.time)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): User2ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_user_for_message, parent, false)
        return User2ViewHolder(view)
    }

    override fun onBindViewHolder(holder: User2ViewHolder, position: Int) {
        val user = users[position]

        holder.userName.text = user.getUserName()
        holder.time.text = DateTimeHelper.formatTimestampUserList(user.getLastTimestamp())

        if(user.getLastMessageType()=="text"){
            holder.lastMessage.text = user.getLastMessage()
        }else if(user.getLastMessageType()=="image"){
            holder.lastMessage.text = "Sent a photo"
        }else if(user.getLastMessageType()=="audio"){
            holder.lastMessage.text = "Sent a audio"
        }else if(user.getLastMessageType()=="video"){
            holder.lastMessage.text = "Sent a video"
        }else if(user.getLastMessageType()=="file"){
            holder.lastMessage.text = "Sent a attachment"
        }



        // Load profile picture using Glide or any image loader
        val profileUrl = user.getProfilePic()
        if (profileUrl.isNotEmpty()) {
            Glide.with(context)
                .load(profileUrl)
                .placeholder(R.drawable.ic_profile)
                .into(holder.profilePic)
        } else {
            holder.profilePic.setImageResource(R.drawable.ic_profile)
        }



        if(user.getUnreadStatus()==1){
            holder.lastMessage.setTypeface(null, android.graphics.Typeface.BOLD)
            holder.userName.setTypeface(null, android.graphics.Typeface.BOLD)
            holder.time.setTypeface(null, android.graphics.Typeface.BOLD)
        }


        holder.itemView.setOnClickListener {
            var intent = Intent(context, MessageActivity::class.java)
            intent.putExtra("opponent_id", user.getChatUserId())
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = users.size
}
