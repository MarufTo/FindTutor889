package com.example.findtutor.BLL

import com.example.findtutor.Interface.ITuitionPostBLL
import com.example.findtutor.Model.TuitionPost
import java.text.SimpleDateFormat
import java.util.Locale

class TuitionPostBLL : ITuitionPostBLL {

    override fun validatePost(post: TuitionPost): String? {
        if (post.getTitle().isNullOrBlank() ||
            post.getDescription().isNullOrBlank() ||
            post.getPhone().isNullOrBlank() ||
            post.getCurriculumType().isNullOrBlank() ||
            post.getDivision().isNullOrBlank() ||
            post.getDistrict().isNullOrBlank() ||
            post.getThana().isNullOrBlank() ||
            post.getArea().isNullOrBlank()
        ) {
            return "All fields are required"
        }

        if (post.getPhone()!!.length < 10) {
            return "Invalid phone number"
        }

        return null
    }


    // Example: filter by title or curriculum type
    override fun filterPosts(posts: List<TuitionPost>, keyword: String?, curriculumType: String?): List<TuitionPost> {
        return posts.filter { post ->
            val matchesKeyword = keyword.isNullOrBlank() || post.getTitle()?.contains(keyword, ignoreCase = true) == true
            val matchesCurriculum = curriculumType.isNullOrBlank() || post.getCurriculumType() == curriculumType
            matchesKeyword && matchesCurriculum
        }
    }







    override fun filterSimilarPost(post: TuitionPost, postList: List<TuitionPost>): List<TuitionPost> {
        return postList.filter { p ->
            p.getPostId() != post.getPostId() && // current post বাদ
                    p.getDivision() == post.getDivision() &&
                    p.getDistrict() == post.getDistrict() &&
                    p.getThana() == post.getThana()
        }
    }




}
