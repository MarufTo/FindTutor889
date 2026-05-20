package com.example.findtutor.ViewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.findtutor.Adapter.TutorServiceAdapter
import com.example.findtutor.Model.Review
import com.example.findtutor.Model.Tutor
import com.example.findtutor.Service.ReviewService
import com.example.findtutor.Service.TutorService


class ReviewViewModel(application: Application): AndroidViewModel(application) {

    private val reviewService : ReviewService = TutorServiceAdapter(application)


    private val _reviews = MutableLiveData<List<Review>>()
    val reviews: LiveData<List<Review>> get() = _reviews


    // Insert review
    fun insertReview(review: Review,tutor: Tutor): Boolean {
        return reviewService.insertReview(review,tutor)
    }

    // Load reviews by tutorId
    fun loadReviewsByTutorId(tutorId: Int) {
        val list = reviewService.getReviewsByTutorId(tutorId)
        _reviews.postValue(list)
    }


}