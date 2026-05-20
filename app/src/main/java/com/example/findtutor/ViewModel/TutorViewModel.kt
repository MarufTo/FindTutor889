package com.example.findtutor.ViewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.findtutor.ModelForList.TutorForList
import com.example.findtutor.Service.TutorService

class TutorViewModel(application: Application): AndroidViewModel(application){

    private val tutorService = TutorService(getApplication())

    private val _tutorList = MutableLiveData<List<TutorForList>>()
    val tutorList: LiveData<List<TutorForList>> get() = _tutorList

    fun loadAllTutors() {
        val list = tutorService.getAllTutors()
        _tutorList.value = list
    }

}