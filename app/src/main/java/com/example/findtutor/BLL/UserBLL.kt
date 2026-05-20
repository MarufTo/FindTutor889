package com.example.findtutor.BLL

import com.example.findtutor.Model.Tutor
import com.example.findtutor.Model.TutorEducation
import com.example.findtutor.Model.TutorExperience
import com.example.findtutor.Model.User


class UserBLL {

    fun validateUser(user: User): String? {
        if (user.getFullName().isNullOrBlank() ||
            user.getEmail().isNullOrBlank() ||
            user.getPhone().isNullOrBlank() ||
            user.getPassword().isNullOrBlank()
        ) {
            return "All fields are required"
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(user.getEmail()!!).matches()) {
            return "Invalid email format"
        }

        if (user.getPassword()!!.length < 6) {
            return "Password must be at least 6 characters"
        }

        return null
    }




}
