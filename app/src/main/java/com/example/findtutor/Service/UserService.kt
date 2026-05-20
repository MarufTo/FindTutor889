package com.example.findtutor.Service

import android.app.Application
import android.content.Context
import com.example.findtutor.BLL.UserBLL
import com.example.findtutor.Class.PrefManager
import com.example.findtutor.Model.Tutor
import com.example.findtutor.Model.TutorEducation
import com.example.findtutor.Model.TutorExperience
import com.example.findtutor.Model.User
import com.example.findtutor.ModelForList.TutorForList
import com.example.findtutor.Repository.UserRepository


class UserService(
    private val context : Context
) {
    private val repository = UserRepository(context)
    private val businessLogic = UserBLL()

    fun signUpUser(user: User): String {
        val validationError = businessLogic.validateUser(user)
        if (validationError != null) {
            return validationError
        }

        if (repository.isEmailExists(user.getEmail()!!)) {
            return "Email already exists"
        }

        val inserted = repository.insertUser(user)
        return if (inserted) "Sign Up Successful" else "Sign Up Failed"
    }


    fun loginUser(email: String, password: String): String {
        val user = repository.getUserByEmail(email)
        if (user == null) {
            return "Email not registered"
        } else if (user.getPassword() != password) {
            return "Invalid password"
        } else {
            PrefManager.setLoggedIn(context, user)
            return "Login Successful"
        }
    }

    fun getUserById(user_id: Int): User? {
        val user = repository.getUserById(user_id)
        return user
    }

    fun updateUser(user: User): String {
        // Validate user before updating
        val validationError = businessLogic.validateUser(user)
        if (validationError != null) {
            return validationError
        }

        // Update user in repository
        val updated = repository.updateUser(user)
        return if (updated) "User updated successfully" else "User update failed"
    }







}
