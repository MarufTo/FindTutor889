package com.example.findtutor.Repository

import android.content.ContentValues
import android.content.Context
import com.example.findtutor.Database.DatabaseHelper
import com.example.findtutor.Model.Review
import com.example.findtutor.Model.Tutor

class ReviewRepository(private val context: Context) {
    private val dbHelper = DatabaseHelper.getInstance(context)

    fun insertReview(review: Review): Long {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("tutor_id", review.getTutorId())
            put("studentName", review.getStudentName())
            put("rating", review.getRating())
            put("comment", review.getComment())
            put("created_at", review.getCreatedAt() ?: System.currentTimeMillis())
        }

        val result = db.insert("Reviews", null, values)
        db.close()
        return result
    }


    fun getReviewsByTutorId(tutorId: Int): List<Review> {
        val reviews = mutableListOf<Review>()
        val db = dbHelper.readableDatabase

        val cursor = db.rawQuery(
            "SELECT * FROM Reviews WHERE tutor_id = ? ORDER BY created_at DESC",
            arrayOf(tutorId.toString())
        )

        cursor.use {
            if (it.moveToFirst()) {
                do {
                    val review = Review()
                    review.setReviewId(it.getInt(it.getColumnIndexOrThrow("review_id")))
                    review.setTutorId(it.getInt(it.getColumnIndexOrThrow("tutor_id")))
                    review.setStudentName(it.getString(it.getColumnIndexOrThrow("studentName")))
                    review.setRating(it.getInt(it.getColumnIndexOrThrow("rating")))
                    review.setComment(it.getString(it.getColumnIndexOrThrow("comment")))
                    review.setCreatedAt(it.getLong(it.getColumnIndexOrThrow("created_at")))

                    reviews.add(review)
                } while (it.moveToNext())
            }

        }

        db.close()
        return reviews
    }
}
