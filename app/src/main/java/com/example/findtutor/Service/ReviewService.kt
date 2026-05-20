package com.example.findtutor.Service

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import com.example.findtutor.Adapter.TutorServiceAdapter
import com.example.findtutor.Model.Review
import com.example.findtutor.Model.Tutor
import com.example.findtutor.Repository.ReviewRepository

abstract  class ReviewService(context: Context) {
    abstract fun updateTutor(tutor: Tutor): String
    private val reviewRepository = ReviewRepository(context)

    fun insertReview(review: Review,tutor : Tutor): Boolean {
        val result = reviewRepository.insertReview(review)
        if (result != -1L) {
            updateTutor(tutor)
        }
        return result != -1L
    }


    fun getReviewsByTutorId(tutorId: Int): List<Review> {
        return reviewRepository.getReviewsByTutorId(tutorId)
    }
}










