package com.example.findtutor.Repository

import android.content.ContentValues
import android.content.Context
import com.example.findtutor.Database.DatabaseHelper
import com.example.findtutor.Model.TuitionPost
import com.example.findtutor.ModelForList.SearchData

class TuitionPostRepository(  private val context : Context) {

    private val dbHelper = DatabaseHelper.getInstance(context)

    fun insertPost(post: TuitionPost): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("poster_id", post.getPosterId())
            put("title", post.getTitle())
            put("description", post.getDescription())
            put("tutor_gender", post.getTutorGender())
            put("phone", post.getPhone())
            put("curriculum_type", post.getCurriculumType())
            put("salary", post.getBudget())
            put("division", post.getDivision())
            put("district", post.getDistrict())
            put("thana", post.getThana())
            put("area", post.getArea())
            put("status", post.getStatus())
            put("created_at", post.getCreatedAt())
        }
        val id = db.insert("TuitionPosts", null, values)
        db.close()
        return id != -1L
    }

    fun updatePost(post: TuitionPost): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("title", post.getTitle())
            put("description", post.getDescription())
            put("tutor_gender", post.getTutorGender())
            put("phone", post.getPhone())
            put("curriculum_type", post.getCurriculumType())
            put("salary", post.getBudget())
            put("division", post.getDivision())
            put("district", post.getDistrict())
            put("thana", post.getThana())
            put("area", post.getArea())
            put("status", post.getStatus())
            put("created_at", post.getCreatedAt())
        }
        val rows = db.update(
            "TuitionPosts",
            values,
            "post_id = ?",
            arrayOf(post.getPostId().toString())
        )
        db.close()
        return rows > 0
    }

    fun deletePost(postId: Int): Boolean {
        val db = dbHelper.writableDatabase
        val rows = db.delete(
            "TuitionPosts",
            "post_id = ?",
            arrayOf(postId.toString())
        )
        db.close()
        return rows > 0
    }







    fun getAllPosts(search: SearchData): List<TuitionPost> {
        val db = dbHelper.readableDatabase
        val list = mutableListOf<TuitionPost>()

        val selectionArgs = mutableListOf<String>()
        val conditions = mutableListOf<String>()

        if (search.gender.isNotEmpty() ) {
            conditions.add("tutor_gender LIKE ?")
            selectionArgs.add("%${search.gender}%")
        }

        // CurriculumType
        if (search.curriculumType.isNotEmpty() && search.curriculumType != "All") {
            conditions.add("curriculum_type LIKE ?")
            selectionArgs.add("%${search.curriculumType}%")
        }

        // Division
        if (search.division.isNotEmpty() && search.division != "All") {
            conditions.add("division LIKE ?")
            selectionArgs.add("%${search.division}%")
        }

        // District
        if (search.district.isNotEmpty() && search.district != "All") {
            conditions.add("district LIKE ?")
            selectionArgs.add("%${search.district}%")
        }

        // Thana
        if (search.thana.isNotEmpty() && search.thana != "All") {
            conditions.add("thana LIKE ?")
            selectionArgs.add("%${search.thana}%")
        }

        // Salary range
        conditions.add("salary BETWEEN ? AND ?")
        selectionArgs.add(search.minSalary.toString())
        selectionArgs.add(search.maxSalary.toString())

        val whereClause = if (conditions.isNotEmpty()) {
            "WHERE " + conditions.joinToString(" AND ")
        } else {
            ""
        }
        val query = "SELECT * FROM TuitionPosts $whereClause ORDER BY post_id DESC"
        val cursor = db.rawQuery(query, selectionArgs.toTypedArray())

        if (cursor.moveToFirst()) {
            do {
                val post = TuitionPost(
                    postId = cursor.getInt(cursor.getColumnIndexOrThrow("post_id")),
                    posterId = cursor.getInt(cursor.getColumnIndexOrThrow("poster_id")),
                    title = cursor.getString(cursor.getColumnIndexOrThrow("title")),
                    description = cursor.getString(cursor.getColumnIndexOrThrow("description")),
                    tutorGender = cursor.getString(cursor.getColumnIndexOrThrow("tutor_gender")),
                    phone = cursor.getString(cursor.getColumnIndexOrThrow("phone")),
                    curriculumType = cursor.getString(cursor.getColumnIndexOrThrow("curriculum_type")),
                    salary = cursor.getDouble(cursor.getColumnIndexOrThrow("salary")),
                    division = cursor.getString(cursor.getColumnIndexOrThrow("division")),
                    district = cursor.getString(cursor.getColumnIndexOrThrow("district")),
                    thana = cursor.getString(cursor.getColumnIndexOrThrow("thana")),
                    area = cursor.getString(cursor.getColumnIndexOrThrow("area")),
                    status = cursor.getString(cursor.getColumnIndexOrThrow("status")),
                    createdAt = cursor.getLong(cursor.getColumnIndexOrThrow("created_at"))
                )
                list.add(post)
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return list
    }




    fun getPostsByPosterId(posterId: Int): List<TuitionPost> {
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            "TuitionPosts",
            null,
            "poster_id = ?",
            arrayOf(posterId.toString()),
            null,
            null,
            "post_id DESC"
        )

        val list = mutableListOf<TuitionPost>()
        if (cursor.moveToFirst()) {
            do {
                val post = TuitionPost().apply {
                    setPostId(cursor.getInt(cursor.getColumnIndexOrThrow("post_id")))
                    setPosterId(cursor.getInt(cursor.getColumnIndexOrThrow("poster_id")))
                    setTitle(cursor.getString(cursor.getColumnIndexOrThrow("title")))
                    setDescription(cursor.getString(cursor.getColumnIndexOrThrow("description")))
                    setTutorGender(cursor.getString(cursor.getColumnIndexOrThrow("tutor_gender")))
                    setPhone(cursor.getString(cursor.getColumnIndexOrThrow("phone")))
                    setCurriculumType(cursor.getString(cursor.getColumnIndexOrThrow("curriculum_type")))
                    setBudget(cursor.getDouble(cursor.getColumnIndexOrThrow("salary")))
                    setDivision(cursor.getString(cursor.getColumnIndexOrThrow("division")))
                    setDistrict(cursor.getString(cursor.getColumnIndexOrThrow("district")))
                    setThana(cursor.getString(cursor.getColumnIndexOrThrow("thana")))
                    setArea(cursor.getString(cursor.getColumnIndexOrThrow("area")))
                    setStatus(cursor.getString(cursor.getColumnIndexOrThrow("status")))
                    setCreatedAt(cursor.getLong(cursor.getColumnIndexOrThrow("created_at")))
                }
                list.add(post)
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return list
    }


    fun getPostByPostId(postId: Int): TuitionPost? {
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            "TuitionPosts",
            null,
            "post_id = ?",
            arrayOf(postId.toString()),
            null,
            null,
            null
        )

        var post: TuitionPost? = null
        if (cursor.moveToFirst()) {
            post = TuitionPost().apply {
                setPostId(cursor.getInt(cursor.getColumnIndexOrThrow("post_id")))
                setPosterId(cursor.getInt(cursor.getColumnIndexOrThrow("poster_id")))
                setTitle(cursor.getString(cursor.getColumnIndexOrThrow("title")))
                setDescription(cursor.getString(cursor.getColumnIndexOrThrow("description")))
                setTutorGender(cursor.getString(cursor.getColumnIndexOrThrow("tutor_gender")))
                setPhone(cursor.getString(cursor.getColumnIndexOrThrow("phone")))
                setCurriculumType(cursor.getString(cursor.getColumnIndexOrThrow("curriculum_type")))
                setBudget(cursor.getDouble(cursor.getColumnIndexOrThrow("salary")))
                setDivision(cursor.getString(cursor.getColumnIndexOrThrow("division")))
                setDistrict(cursor.getString(cursor.getColumnIndexOrThrow("district")))
                setThana(cursor.getString(cursor.getColumnIndexOrThrow("thana")))
                setArea(cursor.getString(cursor.getColumnIndexOrThrow("area")))
                setStatus(cursor.getString(cursor.getColumnIndexOrThrow("status")))
                setCreatedAt(cursor.getLong(cursor.getColumnIndexOrThrow("created_at")))
            }
        }

        cursor.close()
        db.close()
        return post
    }


}
