package com.example.findtutor.ViewModel


import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import com.example.findtutor.BLL.UserBLL
import com.example.findtutor.Database.DatabaseHelper
import com.example.findtutor.Model.User
import com.example.findtutor.Repository.UserRepository
import com.example.findtutor.Service.UserService


class SignUpViewModel(application: Application) : AndroidViewModel(application) {

    private val service = UserService(getApplication())

    val signUpResult = MutableLiveData<String>()

    fun signUp(fullName: String?, email: String?, phone: String?, password: String?, role: String = "student") {
        val user = User()
        user.setFullName(fullName)
        user.setEmail(email)
        user.setPhone(phone)
        user.setPassword(password)
        user.setRole(role)
        user.setProfilePic("")

        val result = service.signUpUser(user)
        signUpResult.value = result
    }
}
