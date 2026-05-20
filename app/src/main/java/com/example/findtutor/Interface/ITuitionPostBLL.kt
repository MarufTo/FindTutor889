package com.example.findtutor.Interface

import com.example.findtutor.Model.TuitionPost

interface ITuitionPostBLL {
    fun validatePost(post: TuitionPost): String?
    fun filterPosts(posts: List<TuitionPost>, keyword: String? = null, curriculumType: String? = null): List<TuitionPost>
    fun filterSimilarPost(post: TuitionPost, postList : List<TuitionPost>): List<TuitionPost>

}
