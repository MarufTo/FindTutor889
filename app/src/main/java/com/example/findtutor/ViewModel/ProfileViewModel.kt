package com.example.findtutor.ViewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.findtutor.BLL.UserBLL
import com.example.findtutor.Class.PrefManager
import com.example.findtutor.Database.DatabaseHelper
import com.example.findtutor.Model.Tutor
import com.example.findtutor.Model.TutorEducation
import com.example.findtutor.Model.TutorExperience
import com.example.findtutor.Model.User
import com.example.findtutor.ModelForList.TutorForList
import com.example.findtutor.Repository.UserRepository
import com.example.findtutor.Service.TutorService
import com.example.findtutor.Service.UserService

class ProfileViewModel(application: Application) : AndroidViewModel(application) {

    private val userService = UserService(getApplication())
    private val tutorService = TutorService(getApplication())

    private val _tutorEducationList = MutableLiveData<List<TutorEducation>>()
    val tutorEducationList: LiveData<List<TutorEducation>> get() = _tutorEducationList

    private val _tutorExperienceList = MutableLiveData<List<TutorExperience>>()
    val tutorExperienceList: LiveData<List<TutorExperience>> get() = _tutorExperienceList



    fun getSingleUser(user_id : Int): User?{
        return userService.getUserById(user_id)
    }

    fun updateUser(user: User): String {
        return userService.updateUser(user)
    }

    fun insertTutor(tutor: Tutor): String {
        val result = tutorService.insertTutor(tutor)
        return result
    }

    fun updateTutor(tutor: Tutor): String {
        val result = tutorService.updateTutor(tutor)
        return result
    }

    fun loadTutorByTutorId(tutorId: Int) : Tutor? {
        val result = tutorService.getTutorByTutorId(tutorId)
        return result
    }


    // TutorEducation
    fun insertTutorEducation(edu: TutorEducation) {
        val result = tutorService.insertTutorEducation(edu)
        if (result == "Tutor education inserted") {
            val updatedList = _tutorEducationList.value?.toMutableList() ?: mutableListOf()
            updatedList.add(edu)
            _tutorEducationList.value = updatedList
        }
    }

    fun deleteTutorEducation(id: Int) {
        val success = tutorService.deleteTutorEducationById(id)
        if (success) {
            val updatedList = _tutorEducationList.value?.filter { it.id != id }
            _tutorEducationList.value = updatedList
        }
    }

    // TutorExperience
    fun insertTutorExperience(exp: TutorExperience) {
        val result = tutorService.insertTutorExperience(exp)
        if (result == "Tutor experience inserted") {
            val updatedList = _tutorExperienceList.value?.toMutableList() ?: mutableListOf()
            updatedList.add(exp)
            _tutorExperienceList.value = updatedList
        }
    }

    fun deleteTutorExperience(id: Int) {
        val success = tutorService.deleteTutorExperienceById(id)
        if (success) {
            val updatedList = _tutorExperienceList.value?.filter { it.id != id }
            _tutorExperienceList.value = updatedList
        }
    }



    fun loadTutorEducation(tutorId: Int) {
        val list = tutorService.getTutorEducation(tutorId)
        _tutorEducationList.value = list
    }

    fun loadTutorExperience(tutorId: Int) {
        val list = tutorService.getTutorExperience(tutorId)
        _tutorExperienceList.value = list
    }


}
