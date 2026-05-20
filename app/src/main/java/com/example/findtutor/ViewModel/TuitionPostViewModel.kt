package com.example.findtutor.ViewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import com.example.findtutor.BLL.TuitionPostBLL
import com.example.findtutor.Class.PrefManager
import com.example.findtutor.Database.DatabaseHelper
import com.example.findtutor.Interface.ITuitionPostBLL
import com.example.findtutor.Model.TuitionPost
import com.example.findtutor.Model.User
import com.example.findtutor.ModelForList.SearchData
import com.example.findtutor.Repository.TuitionPostRepository
import com.example.findtutor.Service.TuitionPostService
import com.example.findtutor.Service.UserService

class TuitionPostViewModel(application: Application) : AndroidViewModel(application) {

    private val tutionPostService = TuitionPostService(getApplication())


    val addPostResult = MutableLiveData<String>()

    val postsLiveData = MutableLiveData<List<TuitionPost>>()

    fun addPost(post: TuitionPost) {
        val result = tutionPostService.addPost(post)
        addPostResult.value = result
    }

    fun updatePost(post: TuitionPost) {
        val result = tutionPostService.updatePost(post)
        addPostResult.value = result
    }

    fun deletePost(postId: Int) {
        val result = tutionPostService.deletePost(postId)
        addPostResult.value = result
    }

    fun loadAllPost(search : SearchData) {
        var user  = PrefManager.getUserData(getApplication())
        val posts = tutionPostService.getAllPosts(search)
        postsLiveData.value = posts
    }


    fun loadPostById() {
        var user  = PrefManager.getUserData(getApplication())
        val posts = tutionPostService.getPostById(user!!.getUserId()!!.toInt())
        postsLiveData.value = posts
    }


    fun getPostDetails(postId: Int): Pair<TuitionPost, User>? {
     return tutionPostService.getPostDetails(postId)
    }


    fun loadSimilarPost(post: TuitionPost) {
        val posts = tutionPostService.getSimilarPost(post)
        postsLiveData.value = posts
    }

}
