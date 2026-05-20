package com.example.findtutor.Repository

import android.content.ContentValues
import android.content.Context
import com.example.findtutor.Database.DatabaseHelper
import com.example.findtutor.Model.Tutor
import com.example.findtutor.Model.TutorEducation
import com.example.findtutor.Model.TutorExperience
import com.example.findtutor.ModelForList.TutorForList

class TutorRepository(private val context : Context) {

    private val dbHelper = DatabaseHelper.getInstance(context)

    fun insertTutor(tutor: Tutor): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("tutor_id", tutor.getTutorId())
            put("dob", tutor.getDob())
            put("gender", tutor.getGender())
            put("division", tutor.getDivision())
            put("district", tutor.getDistrict())
            put("thana", tutor.getThana())
            put("area", tutor.getArea())
            put("bio", tutor.getBio())
            put("tution_subjects", tutor.getTutionSubjects())
            put("preferable_classes", tutor.getPreferableClasses())
            put("salary", tutor.getSalary())
            put("total_students", tutor.getTotalStudents())
            put("year_of_experience", tutor.getYearOfExperience())
            put("skills", tutor.getSkills())
            put("qualification", tutor.getQualification())
            put("status", tutor.getStatus())
            put("rating", 0.0)
            put("total_review", 0)
        }
        val id = db.insert("Tutor", null, values)
        db.close()
        return id != -1L
    }


    fun updateTutor(tutor: Tutor): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("dob", tutor.getDob())
            put("gender", tutor.getGender())
            put("division", tutor.getDivision())
            put("district", tutor.getDistrict())
            put("thana", tutor.getThana())
            put("area", tutor.getArea())
            put("bio", tutor.getBio())
            put("tution_subjects", tutor.getTutionSubjects())
            put("preferable_classes", tutor.getPreferableClasses())
            put("salary", tutor.getSalary())
            put("total_students", tutor.getTotalStudents())
            put("year_of_experience", tutor.getYearOfExperience())
            put("skills", tutor.getSkills())
            put("qualification", tutor.getQualification())
            put("status", tutor.getStatus())
            put("rating", tutor.getRating())
            put("total_review", tutor.getTotalReview())
        }
        val rowsAffected = db.update(
            "Tutor",
            values,
            "tutor_id = ?",
            arrayOf(tutor.getTutorId().toString())
        )
        db.close()
        return rowsAffected > 0
    }



    fun getTutorByTutorId(tutorId: Int): Tutor? {
        val db = dbHelper.readableDatabase
        var tutor: Tutor? = null

        val cursor = db.query(
            "Tutor",
            arrayOf(
                "tutor_id", "dob", "gender", "division", "district", "thana", "area",
                "bio", "tution_subjects", "preferable_classes", "salary",
                "total_students", "year_of_experience", "skills", "qualification",
                "status", "rating", "total_review"   // ⭐ Added
            ),
            "tutor_id = ?",
            arrayOf(tutorId.toString()),
            null, null, null
        )

        if (cursor.moveToFirst()) {
            tutor = Tutor(
                tutorId = cursor.getInt(cursor.getColumnIndexOrThrow("tutor_id")),
                dob = cursor.getString(cursor.getColumnIndexOrThrow("dob")),
                gender = cursor.getString(cursor.getColumnIndexOrThrow("gender")),
                division = cursor.getString(cursor.getColumnIndexOrThrow("division")),
                district = cursor.getString(cursor.getColumnIndexOrThrow("district")),
                thana = cursor.getString(cursor.getColumnIndexOrThrow("thana")),
                area = cursor.getString(cursor.getColumnIndexOrThrow("area")),
                bio = cursor.getString(cursor.getColumnIndexOrThrow("bio")),
                tutionSubjects = cursor.getString(cursor.getColumnIndexOrThrow("tution_subjects")),
                preferableClasses = cursor.getString(cursor.getColumnIndexOrThrow("preferable_classes")),
                salary = cursor.getString(cursor.getColumnIndexOrThrow("salary")),
                totalStudents = cursor.getString(cursor.getColumnIndexOrThrow("total_students")),
                yearOfExperience = cursor.getString(cursor.getColumnIndexOrThrow("year_of_experience")),
                skills = cursor.getString(cursor.getColumnIndexOrThrow("skills")),
                qualification = cursor.getString(cursor.getColumnIndexOrThrow("qualification")),
                status = cursor.getString(cursor.getColumnIndexOrThrow("status")),
                rating = cursor.getDouble(cursor.getColumnIndexOrThrow("rating")),               // ⭐ Added
                totalReview = cursor.getInt(cursor.getColumnIndexOrThrow("total_review"))        // ⭐ Added
            )
        }

        cursor.close()
        db.close()
        return tutor
    }


    fun getAllTutors(): List<TutorForList> {
        val db = dbHelper.readableDatabase
        val tutorList = mutableListOf<TutorForList>()

        // SQL query: Join Users, Tutor, and first Tutor_Education for each tutor
        val query = """
        SELECT U.user_id, U.full_name, U.profile_pic,
               T.rating, T.total_review,
               TE.school, TE.subjects
        FROM Tutor T
        INNER JOIN Users U ON T.tutor_id = U.user_id
        LEFT JOIN Tutor_Education TE ON TE.id = (
            SELECT id 
            FROM Tutor_Education 
            WHERE tutor_id = T.tutor_id 
            ORDER BY id ASC 
            LIMIT 1
        )
    """.trimIndent()

        val cursor = db.rawQuery(query, null)

        if (cursor.moveToFirst()) {
            do {
                val tutor = TutorForList(
                    tutorId = cursor.getInt(cursor.getColumnIndexOrThrow("user_id")),
                    fullName = cursor.getString(cursor.getColumnIndexOrThrow("full_name")),
                    profilePic = cursor.getString(cursor.getColumnIndexOrThrow("profile_pic")),
                    rating = cursor.getDouble(cursor.getColumnIndexOrThrow("rating")),
                    school = cursor.getString(cursor.getColumnIndexOrThrow("school")),
                    subjects = cursor.getString(cursor.getColumnIndexOrThrow("subjects")),
                )
                tutorList.add(tutor)
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return tutorList
    }





    // Insert single TutorEducation
    fun insertTutorEducation(edu: TutorEducation): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("tutor_id", edu.tutorId)
            put("school", edu.school)
            put("subjects", edu.subjects)
            put("year", edu.year)
        }
        val id = db.insert("Tutor_Education", null, values)
        if (id != -1L) edu.id = id.toInt() // set generated id
        db.close()
        return id != -1L
    }

    // Delete single TutorEducation by its unique id
    fun deleteTutorEducationById(id: Int): Boolean {
        val db = dbHelper.writableDatabase
        val rows = db.delete("Tutor_Education", "id = ?", arrayOf(id.toString()))
        db.close()
        return rows > 0
    }

    // Insert single TutorExperience
    fun insertTutorExperience(exp: TutorExperience): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("tutor_id", exp.tutorId)
            put("title", exp.title)
            put("description", exp.description)
            put("year", exp.year)
        }
        val id = db.insert("Tutor_Experience", null, values)
        if (id != -1L) exp.id = id.toInt() // set generated id
        db.close()
        return id != -1L
    }

    // Delete single TutorExperience by its unique id
    fun deleteTutorExperienceById(id: Int): Boolean {
        val db = dbHelper.writableDatabase
        val rows = db.delete("Tutor_Experience", "id = ?", arrayOf(id.toString()))
        db.close()
        return rows > 0
    }

    // Get all TutorEducation by tutorId
    fun getTutorEducationByTutorId(tutorId: Int): List<TutorEducation> {
        val db = dbHelper.readableDatabase
        val list = mutableListOf<TutorEducation>()

        val cursor = db.query(
            "Tutor_Education",
            arrayOf("id", "tutor_id", "school", "subjects", "year"),
            "tutor_id = ?",
            arrayOf(tutorId.toString()),
            null, null, null
        )

        if (cursor.moveToFirst()) {
            do {
                val edu = TutorEducation(
                    tutorId = cursor.getInt(cursor.getColumnIndexOrThrow("tutor_id")),
                    school = cursor.getString(cursor.getColumnIndexOrThrow("school")),
                    subjects = cursor.getString(cursor.getColumnIndexOrThrow("subjects")),
                    year = cursor.getInt(cursor.getColumnIndexOrThrow("year"))
                )
                edu.id = cursor.getInt(cursor.getColumnIndexOrThrow("id")) // set unique id
                list.add(edu)
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return list
    }

    // Get all TutorExperience by tutorId
    fun getTutorExperienceByTutorId(tutorId: Int): List<TutorExperience> {
        val db = dbHelper.readableDatabase
        val list = mutableListOf<TutorExperience>()

        val cursor = db.query(
            "Tutor_Experience",
            arrayOf("id", "tutor_id", "title", "description", "year"),
            "tutor_id = ?",
            arrayOf(tutorId.toString()),
            null, null, null
        )

        if (cursor.moveToFirst()) {
            do {
                val exp = TutorExperience(
                    tutorId = cursor.getInt(cursor.getColumnIndexOrThrow("tutor_id")),
                    title = cursor.getString(cursor.getColumnIndexOrThrow("title")),
                    description = cursor.getString(cursor.getColumnIndexOrThrow("description")),
                    year = cursor.getInt(cursor.getColumnIndexOrThrow("year"))
                )
                exp.id = cursor.getInt(cursor.getColumnIndexOrThrow("id")) // set unique id
                list.add(exp)
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return list
    }


}