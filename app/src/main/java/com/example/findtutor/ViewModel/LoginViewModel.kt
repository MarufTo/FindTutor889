package com.example.findtutor.ViewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.findtutor.BLL.UserBLL
import com.example.findtutor.Class.PrefManager
import com.example.findtutor.Database.DatabaseHelper
import com.example.findtutor.Model.User
import com.example.findtutor.Repository.UserRepository
import com.example.findtutor.Service.UserService

class LoginViewModel(application: Application) : AndroidViewModel(application) {

    private val service = UserService(getApplication())

    private val _loginResult = MutableLiveData<String>()
    val loginResult: LiveData<String> get() = _loginResult


    fun login(email: String, password: String) {

        val result = service.loginUser(email,password)
        _loginResult.postValue(result)



    }
}
