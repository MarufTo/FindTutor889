package com.example.findtutor.Model

class Review {
    private var reviewId: Int? = null
    private var tutorId: Int? = null
    private var studentName: String? = null
    private var rating: Int? = null       // 1–5
    private var comment: String? = null
    private var createdAt: Long? = null  // timestamp

    // Getter & Setter
    fun getReviewId(): Int? {
        return reviewId
    }

    fun setReviewId(id: Int?) {
        this.reviewId = id
    }

    fun getTutorId(): Int? {
        return tutorId
    }

    fun setTutorId(id: Int?) {
        this.tutorId = id
    }

    fun getStudentName(): String? {
        return studentName
    }

    fun setStudentName(name: String?) {
        this.studentName = name
    }

    fun getRating(): Int? {
        return rating
    }

    fun setRating(rating: Int?) {
        this.rating = rating
    }

    fun getComment(): String? {
        return comment
    }

    fun setComment(comment: String?) {
        this.comment = comment
    }

    fun getCreatedAt(): Long? {
        return createdAt
    }

    fun setCreatedAt(createdAt: Long?) {
        this.createdAt = createdAt
    }
}
