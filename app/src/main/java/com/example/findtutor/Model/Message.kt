package com.example.findtutor.Model

class Message(
    private var id: Int = 0,
            private var senderId: Int = 0,
            private var receiverId: Int = 0,
            private var content: String = "",
            private var type: String = "text",     // text,image,audio,video,file
            private var timestamp: Long = System.currentTimeMillis(),
            private var status: String = "sent" //  sent, delivered, read
) {



    // Getter & Setter for id
    fun getId(): Int = id
    fun setId(value: Int) { id = value }

    // Getter & Setter for senderId
    fun getSenderId(): Int = senderId
    fun setSenderId(value: Int) { senderId = value }

    // Getter & Setter for receiverId
    fun getReceiverId(): Int = receiverId
    fun setReceiverId(value: Int) { receiverId = value }

    // Getter & Setter for content
    fun getContent(): String = content
    fun setContent(value: String) { content = value }

    // Getter & Setter for type
    fun getType(): String = type
    fun setType(value: String) { type = value }

    // Getter & Setter for timestamp
    fun getTimestamp(): Long = timestamp
    fun setTimestamp(value: Long) { timestamp = value }

    // Getter & Setter for status
    fun getStatus(): String = status
    fun setStatus(value: String) { status = value }
}

