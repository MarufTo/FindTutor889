package com.example.findtutor.Repository

import android.content.ContentValues
import android.content.Context
import com.example.findtutor.Database.DatabaseHelper
import com.example.findtutor.Model.Tutor
import com.example.findtutor.Model.TutorEducation
import com.example.findtutor.Model.TutorExperience
import com.example.findtutor.Model.User
import com.example.findtutor.ModelForList.TutorForList

class UserRepository(private val context : Context) {

    private val dbHelper = DatabaseHelper.getInstance(context)

    fun insertUser(user: User): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("full_name", user.getFullName())
            put("email", user.getEmail())
            put("phone", user.getPhone())
            put("password", user.getPassword())
            put("role", user.getRole())
            put("profile_pic", user.getProfilePic())
        }
        val id = db.insert("Users", null, values)
        db.close()
        return id != -1L
    }

    fun isEmailExists(email: String): Boolean {
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            "Users",
            arrayOf("user_id"),
            "email = ?",
            arrayOf(email),
            null, null, null
        )
        val exists = cursor.count > 0
        cursor.close()
        db.close()
        return exists
    }

    fun getUserByEmail(email: String): User?{
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            "Users",
            arrayOf("user_id", "full_name", "email", "phone", "password", "role", "profile_pic"),
            "email = ?",
            arrayOf(email),
            null, null, null
        )

        var user: User? = null
        if (cursor.moveToFirst()) {
            user = User().apply{
                setUserId(cursor.getInt(cursor.getColumnIndexOrThrow("user_id")))
                setFullName(cursor.getString(cursor.getColumnIndexOrThrow("full_name")))
                setEmail(cursor.getString(cursor.getColumnIndexOrThrow("email")))
                setPhone(cursor.getString(cursor.getColumnIndexOrThrow("phone")))
                setPassword(cursor.getString(cursor.getColumnIndexOrThrow("password")))
                setRole(cursor.getString(cursor.getColumnIndexOrThrow("role")))
                setProfilePic(cursor.getString(cursor.getColumnIndexOrThrow("profile_pic")))
            }
        }

        cursor.close()
        db.close()
        return user
    }

    fun getUserById(id: Int): User?{
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            "Users",
            arrayOf("user_id", "full_name", "email", "phone", "password", "role", "profile_pic"),
            "user_id = ?",
            arrayOf(id.toString()),
            null, null, null
        )

        var user: User? = null
        if (cursor.moveToFirst()) {
            user = User().apply{
                setUserId(cursor.getInt(cursor.getColumnIndexOrThrow("user_id")))
                setFullName(cursor.getString(cursor.getColumnIndexOrThrow("full_name")))
                setEmail(cursor.getString(cursor.getColumnIndexOrThrow("email")))
                setPhone(cursor.getString(cursor.getColumnIndexOrThrow("phone")))
                setPassword(cursor.getString(cursor.getColumnIndexOrThrow("password")))
                setRole(cursor.getString(cursor.getColumnIndexOrThrow("role")))
                setProfilePic(cursor.getString(cursor.getColumnIndexOrThrow("profile_pic")))
            }
        }

        cursor.close()
        db.close()
        return user
    }

    fun updateUser(user: User): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("full_name", user.getFullName())
            put("email", user.getEmail())
            put("phone", user.getPhone())
            put("password", user.getPassword())
            put("role", user.getRole())
            put("profile_pic", user.getProfilePic())
        }

        val rowsAffected = db.update(
            "Users",
            values,
            "user_id = ?",
            arrayOf(user.getUserId().toString())
        )
        db.close()
        return rowsAffected > 0
    }







}
