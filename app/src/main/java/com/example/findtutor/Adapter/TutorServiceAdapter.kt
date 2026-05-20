package com.example.findtutor.Adapter

import android.content.Context
import com.example.findtutor.Model.Tutor
import com.example.findtutor.Service.ReviewService
import com.example.findtutor.Service.TutorService

class TutorServiceAdapter(
    context: Context

) : ReviewService(context) {
    private val tutorService = TutorService(context)

    override fun updateTutor(tutor: Tutor): String {
        return tutorService.updateTutor(tutor)
    }
}
