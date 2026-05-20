package com.example.findtutor.Model


class ChatList {
    private var userId: Int = 0
    private var chatUserId: Int = 0
    private var lastMessage: String = ""
    private var lastMessageType: String =  "text" // text,image,audio,video,file
    private var lastTimestamp: Long = System.currentTimeMillis()
    private var unreadStatus: Int = 0  // 0 = no unread, 1 = has unread

    // Getter & Setter for userId
    fun getUserId(): Int = userId
    fun setUserId(value: Int) { userId = value }

    // Getter & Setter for chatUserId
    fun getChatUserId(): Int = chatUserId
    fun setChatUserId(value: Int) { chatUserId = value }

    // Getter & Setter for lastMessage
    fun getLastMessage(): String = lastMessage
    fun setLastMessage(value: String) { lastMessage = value }

    // Getter & Setter for lastMessageType
    fun getLastMessageType(): String = lastMessageType
    fun setLastMessageType(value: String) { lastMessageType = value }

    // Getter & Setter for lastTimestamp
    fun getLastTimestamp(): Long = lastTimestamp
    fun setLastTimestamp(value: Long) { lastTimestamp = value }

    // Getter & Setter for unreadStatus
    fun getUnreadStatus(): Int = unreadStatus
    fun setUnreadStatus(value: Int) { unreadStatus = value }
}
