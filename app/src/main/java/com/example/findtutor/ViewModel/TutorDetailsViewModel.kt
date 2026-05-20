package com.example.findtutor.ViewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.findtutor.Model.Review
import com.example.findtutor.Model.Tutor
import com.example.findtutor.Model.TutorEducation
import com.example.findtutor.Model.TutorExperience
import com.example.findtutor.Model.User
import com.example.findtutor.Service.TutorService
import com.example.findtutor.Service.UserService

class TutorDetailsViewModel(application: Application): AndroidViewModel(application) {

    private val userService = UserService(getApplication())
    private val tutorService = TutorService(getApplication())


    fun getSingleUser(user_id : Int): User?{
        return userService.getUserById(user_id)
    }

    fun loadTutorByTutorId(tutorId: Int) : Tutor? {
        val result = tutorService.getTutorByTutorId(tutorId)
        return result
    }

    fun updateTutor(tutor: Tutor): String {
        val result = tutorService.updateTutor(tutor)
        return result
    }

    fun getFirstTutorEducation(tutorId: Int): Pair<TutorEducation?, Boolean> {
        val list = tutorService.getTutorEducation(tutorId)
        return if (list.isNotEmpty()) {
            Pair(list.first(), true)
        } else {
            Pair(null, false)
        }
    }

    fun getFirstTutorExperience(tutorId: Int): Pair<TutorExperience?, Boolean> {
        val list = tutorService.getTutorExperience(tutorId)
        return if (list.isNotEmpty()) {
            Pair(list.first(), true)
        } else {
            Pair(null, false)
        }
    }


}