package com.example.findtutor.Service

import android.content.Context
import com.example.findtutor.BLL.TuitionPostBLL
import com.example.findtutor.Interface.ITuitionPostBLL
import com.example.findtutor.Model.TuitionPost
import com.example.findtutor.Model.User
import com.example.findtutor.ModelForList.SearchData
import com.example.findtutor.Repository.TuitionPostRepository
import com.example.findtutor.Repository.UserRepository
import java.text.SimpleDateFormat
import java.util.*

class TuitionPostService(
    private val context : Context
) {

    private val businessLogic: ITuitionPostBLL = TuitionPostBLL()
    private val tutionPostRepository = TuitionPostRepository(context)
    private val userRepository = UserRepository(context)

    fun addPost(post: TuitionPost): String {
        val validationError = businessLogic.validatePost(post)
        if (validationError != null) return validationError

        post.setStatus("open")
        post.setCreatedAt(System.currentTimeMillis())

        val inserted = tutionPostRepository.insertPost(post)
        return if (inserted) "Post Created Successfully" else "Failed to Create Post"
    }


    fun updatePost(post: TuitionPost): String {
        val validationError = businessLogic.validatePost(post)
        if (validationError != null) return validationError
        val updated = tutionPostRepository.updatePost(post)
        return if (updated) "Post Updated Successfully" else "Failed to Update Post"
    }

    fun deletePost(postId: Int): String {
        val deleted = tutionPostRepository.deletePost(postId)
        return if (deleted) "Post Deleted Successfully" else "Failed to Delete Post"
    }


    fun getAllPosts(search: SearchData): List<TuitionPost> {
        val allPosts = tutionPostRepository.getAllPosts(search)
        return allPosts
    }

    fun getPostById(poster_id: Int): List<TuitionPost> {
        val allPosts = tutionPostRepository.getPostsByPosterId(poster_id)
        return allPosts
    }


    fun getPostDetails(postId: Int): Pair<TuitionPost, User>? {
        var post = tutionPostRepository.getPostByPostId(postId)

        return if (post != null) {
            val user = userRepository.getUserById(post.getPosterId()!!.toInt())
            if (user != null) {
                Pair(post, user)
            } else {
                null
            }
        } else {
            null
        }
    }


    fun getSimilarPost(post : TuitionPost) : List<TuitionPost>{
        var search = SearchData()
        val allPosts = tutionPostRepository.getAllPosts(search)
        return businessLogic.filterSimilarPost(post,allPosts)
    }


}
