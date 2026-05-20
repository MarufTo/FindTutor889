package com.example.findtutor.Repository

import android.content.ContentValues
import android.content.Context
import com.example.findtutor.Database.DatabaseHelper
import com.example.findtutor.Model.ChatList
import com.example.findtutor.Model.Message
import com.example.findtutor.Model.TuitionPost
import com.example.findtutor.ModelForList.UserMessage

class MessageRepository(private val context: Context){

    private val dbHelper = DatabaseHelper.getInstance(context)

    fun insertChatList(chat: ChatList): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("user_id", chat.getUserId())
            put("chat_user_id", chat.getChatUserId())
            put("last_message", chat.getLastMessage())
            put("last_message_type", chat.getLastMessageType())
            put("last_timestamp", chat.getLastTimestamp())
            put("unread_status", chat.getUnreadStatus())
        }
        val id = db.insert("ChatList", null, values)
        db.close()
        return id != -1L
    }



    fun getChatListForUser(userId: Int, search: String): List<UserMessage> {
        val userMessageList = mutableListOf<UserMessage>()
        val db = dbHelper.readableDatabase

        // JOIN query with LIKE for search
        val query = """
        SELECT c.user_id, 
               c.chat_user_id, 
               c.last_message, 
               c.last_message_type, 
               c.last_timestamp, 
               c.unread_status,
               u.full_name, 
               u.profile_pic
        FROM ChatList c
        INNER JOIN Users u ON c.chat_user_id = u.user_id
        WHERE c.user_id = ? AND u.full_name LIKE ?
        ORDER BY c.last_timestamp DESC
    """.trimIndent()

        val cursor = db.rawQuery(query, arrayOf(userId.toString(), "%$search%"))

        if (cursor.moveToFirst()) {
            do {
                val userMessage = UserMessage().apply {
                    setUserId(cursor.getInt(cursor.getColumnIndexOrThrow("user_id")))
                    setChatUserId(cursor.getInt(cursor.getColumnIndexOrThrow("chat_user_id")))
                    setLastMessage(cursor.getString(cursor.getColumnIndexOrThrow("last_message")))
                    setLastMessageType(cursor.getString(cursor.getColumnIndexOrThrow("last_message_type")))
                    setLastTimestamp(cursor.getLong(cursor.getColumnIndexOrThrow("last_timestamp")))
                    setUnreadStatus(cursor.getInt(cursor.getColumnIndexOrThrow("unread_status")))
                    setUserName(cursor.getString(cursor.getColumnIndexOrThrow("full_name")))
                    setProfilePic(cursor.getString(cursor.getColumnIndexOrThrow("profile_pic")))
                }
                userMessageList.add(userMessage)
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return userMessageList
    }



    fun updateChatList(chat: ChatList): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("unread_status", chat.getUnreadStatus())
        }
        val rows = db.update(
            "ChatList",
            values,
            "user_id = ? AND chat_user_id = ?",
            arrayOf(chat.getUserId().toString(), chat.getChatUserId().toString())
        )
        db.close()
        return rows > 0
    }



    fun deleteChatList(userId: Int, chatUserId: Int): Boolean {
        val db = dbHelper.writableDatabase
        val rows = db.delete(
            "ChatList",
            "user_id = ? AND chat_user_id = ?",
            arrayOf(userId.toString(), chatUserId.toString())
        )
        db.close()
        return rows > 0
    }


    fun getConversationMessages(senderId: Int, receiverId: Int): List<Message> {
        val messages = mutableListOf<Message>()
        val db = dbHelper.readableDatabase

        val query = """
        SELECT * FROM Messages
        WHERE (sender_id = ? AND receiver_id = ?)
           OR (sender_id = ? AND receiver_id = ?)
        ORDER BY timestamp ASC
    """.trimIndent()

        val cursor = db.rawQuery(
            query,
            arrayOf(senderId.toString(), receiverId.toString(), receiverId.toString(), senderId.toString())
        )

        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getInt(cursor.getColumnIndexOrThrow("id"))
                val sId = cursor.getInt(cursor.getColumnIndexOrThrow("sender_id"))
                val rId = cursor.getInt(cursor.getColumnIndexOrThrow("receiver_id"))
                val content = cursor.getString(cursor.getColumnIndexOrThrow("content"))
                val type = cursor.getString(cursor.getColumnIndexOrThrow("type"))
                val timestamp = cursor.getLong(cursor.getColumnIndexOrThrow("timestamp"))
                val status = cursor.getString(cursor.getColumnIndexOrThrow("status"))

                messages.add(
                    Message(
                        id = id,
                        senderId = sId,
                        receiverId = rId,
                        content = content,
                        type = type,
                        timestamp = timestamp,
                        status = status
                    )
                )
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return messages
    }



    fun sendMessage(message: Message): Boolean {
        val timestamp = System.currentTimeMillis()
        val db = dbHelper.writableDatabase

        //  Insert message into Messages table
        val messageValues = ContentValues().apply {
            put("sender_id", message.getSenderId())
            put("receiver_id", message.getReceiverId())
            put("content", message.getContent())
            put("type", message.getType())
            put("timestamp", timestamp)
            put("status", message.getStatus())
        }
        val messageId = db.insert("Messages", null, messageValues)

        if (messageId == -1L) {
            db.close()
            return false
        }

        //  Update sender's ChatList
        val senderCursor = db.query(
            "ChatList",
            arrayOf("user_id", "chat_user_id"),
            "user_id = ? AND chat_user_id = ?",
            arrayOf(message.getSenderId().toString(), message.getReceiverId().toString()),
            null, null, null
        )

        val senderValues = ContentValues().apply {
            put("last_message", message.getContent())
            put("last_message_type", message.getType())
            put("last_timestamp", timestamp)
            put("unread_status", 0) // sender has no unread
        }

        if (senderCursor.moveToFirst()) {
            db.update("ChatList", senderValues, "user_id = ? AND chat_user_id = ?", arrayOf(message.getSenderId().toString(), message.getReceiverId().toString()))
        } else {
            senderValues.put("user_id", message.getSenderId())
            senderValues.put("chat_user_id", message.getReceiverId())
            db.insert("ChatList", null, senderValues)
        }
        senderCursor.close()

        // Update receiver's ChatList
        val receiverCursor = db.query(
            "ChatList",
            arrayOf("user_id", "chat_user_id"),
            "user_id = ? AND chat_user_id = ?",
            arrayOf(message.getReceiverId().toString(), message.getSenderId().toString()),
            null, null, null
        )

        val receiverValues = ContentValues().apply {
            put("last_message", message.getContent())
            put("last_message_type", message.getType())
            put("last_timestamp", timestamp)
            put("unread_status", 1) // receiver has unread
        }

        if (receiverCursor.moveToFirst()) {
            db.update("ChatList", receiverValues, "user_id = ? AND chat_user_id = ?", arrayOf(message.getReceiverId().toString(), message.getSenderId().toString()))
        } else {
            receiverValues.put("user_id", message.getReceiverId())
            receiverValues.put("chat_user_id", message.getSenderId())
            db.insert("ChatList", null, receiverValues)
        }
        receiverCursor.close()

        db.close()
        return true
    }













}