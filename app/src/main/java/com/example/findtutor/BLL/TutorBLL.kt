package com.example.findtutor.BLL

import com.example.findtutor.Model.Tutor
import com.example.findtutor.Model.TutorEducation
import com.example.findtutor.Model.TutorExperience

class TutorBLL{

    fun validateTutor(tutor: Tutor): String? {
        if (tutor.getTutorId() == null) return "Tutor ID is required"
        if (tutor.getDob().isNullOrEmpty() || tutor.getDob()=="Select a date") return "Date of Birth is required"
        if (tutor.getGender().isNullOrEmpty() || tutor.getGender()=="Select Gender") return "Gender is required"
        if (tutor.getDivision().isNullOrEmpty() || tutor.getDistrict().isNullOrEmpty() || tutor.getThana().isNullOrEmpty())
            return "Location is required"
        if (tutor.getBio().isNullOrEmpty()) return "Bio is required"
        if (tutor.getSalary() == null) return "Salary is required"
        if (tutor.getYearOfExperience() == null) return "Year of experience is required"
        if (tutor.getStatus().isNullOrEmpty()) return "Status is required"

        return null
    }


    fun validateTutorEducation(edu: TutorEducation): String? {
        if (edu.tutorId == null) return "Tutor ID missing in education"
        if (edu.school.isNullOrEmpty()) return "School is required"

        return null
    }

    fun validateTutorExperience(exp: TutorExperience): String? {
        if (exp.tutorId == null) return "Tutor ID missing in experience"
        if (exp.title.isNullOrEmpty()) return "Title is required"
        return null
    }



}