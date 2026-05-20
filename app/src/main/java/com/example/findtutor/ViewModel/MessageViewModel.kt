package com.example.findtutor.ViewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import com.example.findtutor.BLL.MessageBLL
import com.example.findtutor.BLL.TuitionPostBLL
import com.example.findtutor.Class.PrefManager
import com.example.findtutor.Database.DatabaseHelper
import com.example.findtutor.Interface.IMessageBLL
import com.example.findtutor.Interface.ITuitionPostBLL
import com.example.findtutor.Model.ChatList
import com.example.findtutor.Model.Message
import com.example.findtutor.Model.TuitionPost
import com.example.findtutor.Model.User
import com.example.findtutor.ModelForList.UserMessage
import com.example.findtutor.Repository.MessageRepository
import com.example.findtutor.Repository.TuitionPostRepository
import com.example.findtutor.Service.MessageService
import com.example.findtutor.Service.TuitionPostService
import com.example.findtutor.Service.UserService

class MessageViewModel(application: Application) : AndroidViewModel(application) {


    private val messageService = MessageService(getApplication())

    private val userService = UserService(getApplication())


    val postsLiveData = MutableLiveData<List<UserMessage>>()
    val messagesLiveData = MutableLiveData<List<Message>>()


    fun getChatListForUser( search: String) {
        var user  = PrefManager.getUserData(getApplication())
        val userMessage = messageService.getChatListForUser(user!!.getUserId()!!.toInt(),search)
        postsLiveData.value = userMessage
    }

    fun getConversationMessages(receiverId : Int){
        var user  = PrefManager.getUserData(getApplication())
        val messages = messageService.getConversationMessages(user!!.getUserId()!!.toInt(),receiverId)
        messagesLiveData.value =  messages

    }

    fun getUserById(user_id : Int) : User?{
        val user = userService.getUserById(user_id)
        return user
    }


    fun updateChatList(receiverId : Int): Boolean{
        var user = PrefManager.getUserData(getApplication())
        var chat = ChatList()
        chat.setUserId(user!!.getUserId()!!.toInt())
        chat.setChatUserId(receiverId)
        chat.setUnreadStatus(0)
        return messageService.updateChatList(chat)

    }

    fun sendMessage(senderId: Int, receiverId: Int, content: String) {
        var message  = Message()
        message.setSenderId(senderId)
        message.setReceiverId(receiverId)
        message.setContent(content)
        message.setType("text")
        message.setStatus("sent")
        val success = messageService.sendMessage(message)
        if (success) {
            getConversationMessages(receiverId) // Refresh messages
        }
    }


}