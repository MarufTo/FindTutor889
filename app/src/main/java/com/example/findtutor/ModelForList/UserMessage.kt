package com.example.findtutor.ModelForList

class UserMessage(
    private var userId: Int = 0,
    private var chatUserId: Int = 0,
    private var lastMessage: String = "",
    private var lastMessageType: String = "text", // text, image, audio, video, file
    private var lastTimestamp: Long = System.currentTimeMillis(),
    private var unreadStatus: Int = 0,  // 0 = no unread, 1 = has unread
    private var userName: String = "",
    private var profilePic: String = ""
) {

    // userId
    fun getUserId(): Int = userId
    fun setUserId(value: Int) { userId = value }

    // chatUserId
    fun getChatUserId(): Int = chatUserId
    fun setChatUserId(value: Int) { chatUserId = value }

    // lastMessage
    fun getLastMessage(): String = lastMessage
    fun setLastMessage(value: String) { lastMessage = value }

    // lastMessageType
    fun getLastMessageType(): String = lastMessageType
    fun setLastMessageType(value: String) { lastMessageType = value }

    // lastTimestamp
    fun getLastTimestamp(): Long = lastTimestamp
    fun setLastTimestamp(value: Long) { lastTimestamp = value }

    // unreadStatus
    fun getUnreadStatus(): Int = unreadStatus
    fun setUnreadStatus(value: Int) { unreadStatus = value }

    // userName
    fun getUserName(): String = userName
    fun setUserName(value: String) { userName = value }

    // profilePic
    fun getProfilePic(): String = profilePic
    fun setProfilePic(value: String) { profilePic = value }
}
