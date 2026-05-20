package com.example.findtutor.Service

import android.content.Context
import com.example.findtutor.BLL.MessageBLL
import com.example.findtutor.Interface.IMessageBLL
import com.example.findtutor.Interface.ITuitionPostBLL
import com.example.findtutor.Model.ChatList
import com.example.findtutor.Model.Message
import com.example.findtutor.Model.TuitionPost
import com.example.findtutor.ModelForList.UserMessage
import com.example.findtutor.Repository.MessageRepository
import com.example.findtutor.Repository.TuitionPostRepository

class MessageService(
    private val context: Context
) {


    private val repository = MessageRepository(context)
    private val businessLogic: IMessageBLL = MessageBLL()



    fun getChatListForUser(userId: Int, search: String): List<UserMessage> {
        val allUsers = repository.getChatListForUser(userId, search)
        return allUsers
    }

    fun getConversationMessages(senderId: Int, receiverId: Int): List<Message>{
        var allMessage = repository.getConversationMessages(senderId,receiverId)
        return allMessage

    }


    fun updateChatList(chat: ChatList) : Boolean{
        return repository.updateChatList(chat)
    }

    fun sendMessage(message: Message): Boolean {
        return repository.sendMessage(message)
    }


}