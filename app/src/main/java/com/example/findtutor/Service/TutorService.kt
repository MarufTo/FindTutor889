package com.example.findtutor.Service

import android.content.Context
import com.example.findtutor.BLL.TutorBLL
import com.example.findtutor.Model.Tutor
import com.example.findtutor.Model.TutorEducation
import com.example.findtutor.Model.TutorExperience
import com.example.findtutor.ModelForList.TutorForList
import com.example.findtutor.Repository.TutorRepository

class TutorService( private val context : Context) {
    private val repository = TutorRepository(context)
    private val businessLogic = TutorBLL()


    fun insertTutor(tutor: Tutor): String {
        val validation = businessLogic.validateTutor(tutor)
        if (validation != null) return validation

        return if (repository.insertTutor(tutor)) "Tutor inserted successfully" else "Failed to insert tutor"
    }

    // 2. Update Tutor
    fun updateTutor(tutor: Tutor): String {
        val validation = businessLogic.validateTutor(tutor)
        if (validation != null) return validation

        return if (repository.updateTutor(tutor)) "Tutor updated successfully" else "Failed to update tutor"
    }

    fun getTutorByTutorId(tutorId: Int): Tutor? {
        return repository.getTutorByTutorId(tutorId)
    }

    fun getAllTutors(): List<TutorForList> {
        return repository.getAllTutors()
    }

    // 3. Insert single TutorEducation
    fun insertTutorEducation(edu: TutorEducation): String {
        val validation = businessLogic.validateTutorEducation(edu)
        if (validation != null) return validation

        return if (repository.insertTutorEducation(edu)) "Tutor education inserted"
        else "Failed to insert education"
    }

    // 4. Delete TutorEducation by its unique id
    fun deleteTutorEducationById(id: Int): Boolean {
        return repository.deleteTutorEducationById(id)
    }

    // 5. Insert single TutorExperience
    fun insertTutorExperience(exp: TutorExperience): String {
        val validation = businessLogic.validateTutorExperience(exp)
        if (validation != null) return validation

        return if (repository.insertTutorExperience(exp)) "Tutor experience inserted"
        else "Failed to insert experience"
    }

    // 6. Delete TutorExperience by its unique id
    fun deleteTutorExperienceById(id: Int): Boolean {
        return repository.deleteTutorExperienceById(id)
    }

    // 7. Get TutorEducation List by tutorId
    fun getTutorEducation(tutorId: Int): List<TutorEducation> {
        return repository.getTutorEducationByTutorId(tutorId)
    }

    // 8. Get TutorExperience List by tutorId
    fun getTutorExperience(tutorId: Int): List<TutorExperience> {
        return repository.getTutorExperienceByTutorId(tutorId)
    }




}