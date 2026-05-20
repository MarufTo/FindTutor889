package com.example.findtutor.Database

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper private constructor(context: Context) :
    SQLiteOpenHelper(context, "TuitionAppDB", null, 5) {

    companion object {
        @Volatile
        private var instance: DatabaseHelper? = null

        // Singleton instance getter
        fun getInstance(context: Context): DatabaseHelper {
            return instance ?: synchronized(this) {
                instance ?: DatabaseHelper(context.applicationContext).also { instance = it }
            }
        }
    }

    override fun onCreate(db: SQLiteDatabase) {
        // Users table
        val createUserTable = """
            CREATE TABLE Users (
                user_id INTEGER PRIMARY KEY AUTOINCREMENT,
                full_name TEXT,
                email TEXT UNIQUE,
                phone TEXT, 
                password TEXT,
                role TEXT,
                profile_pic TEXT
            )
        """.trimIndent()
        db.execSQL(createUserTable)

        // Tutor table
        val createTutorTable = """
            CREATE TABLE Tutor (
                tutor_id INTEGER PRIMARY KEY,      
                dob TEXT,
                gender TEXT,
                division TEXT,
                district TEXT,
                thana TEXT,
                area TEXT,
                bio TEXT,
                tution_subjects TEXT,
                preferable_classes TEXT,
                salary TEXT,
                total_students TEXT,
                year_of_experience TEXT,
                skills TEXT,
                qualification TEXT,
                status TEXT,
                rating REAL DEFAULT 0.0,
                total_review INTEGER DEFAULT 0,
                FOREIGN KEY(tutor_id) REFERENCES Users(user_id)
            )
        """.trimIndent()
        db.execSQL(createTutorTable)

        // Tutor_Education table
        val createTutorEducationTable = """
            CREATE TABLE Tutor_Education (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                tutor_id INTEGER,
                school TEXT,
                subjects TEXT,
                year INTEGER,
                FOREIGN KEY(tutor_id) REFERENCES Tutor(tutor_id)
            )
        """.trimIndent()
        db.execSQL(createTutorEducationTable)

        // Tutor_Experience table
        val createTutorExperienceTable = """
            CREATE TABLE Tutor_Experience (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                tutor_id INTEGER,
                title TEXT,
                description TEXT,
                year INTEGER,
                FOREIGN KEY(tutor_id) REFERENCES Tutor(tutor_id)
            )
        """.trimIndent()
        db.execSQL(createTutorExperienceTable)

        // TuitionPosts table
        val createTuitionPostTable = """
            CREATE TABLE TuitionPosts (
                post_id INTEGER PRIMARY KEY AUTOINCREMENT,
                poster_id INTEGER,
                title TEXT,
                description TEXT,
                tutor_gender TEXT,
                phone TEXT,
                curriculum_type TEXT,
                salary REAL,
                division TEXT,
                district TEXT,
                thana TEXT,
                area TEXT,
                status TEXT,
                created_at INTEGER
            )
        """.trimIndent()
        db.execSQL(createTuitionPostTable)

        // Messages table
        val createMessageTable = """
            CREATE TABLE Messages (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                sender_id INTEGER,
                receiver_id INTEGER,
                content TEXT,
                type TEXT,
                timestamp INTEGER,
                status TEXT
            )
        """.trimIndent()
        db.execSQL(createMessageTable)

        // ChatList table
        val createChatListTable = """
            CREATE TABLE ChatList (
                user_id INTEGER,
                chat_user_id INTEGER,
                last_message TEXT,
                last_message_type TEXT,
                last_timestamp INTEGER,
                unread_status INTEGER DEFAULT 0,
                PRIMARY KEY(user_id, chat_user_id)
            )
        """.trimIndent()
        db.execSQL(createChatListTable)

        // Reviews table
        val createReviewsTable = """
            CREATE TABLE Reviews (
                review_id INTEGER PRIMARY KEY AUTOINCREMENT,
                tutor_id INTEGER,
                studentName TEXT,
                rating INTEGER CHECK(rating >= 1 AND rating <= 5),
                comment TEXT,
                created_at INTEGER,
                FOREIGN KEY(tutor_id) REFERENCES Tutor(tutor_id)
            )
        """.trimIndent()
        db.execSQL(createReviewsTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS Users")
        db.execSQL("DROP TABLE IF EXISTS Tutor")
        db.execSQL("DROP TABLE IF EXISTS Tutor_Education")
        db.execSQL("DROP TABLE IF EXISTS Tutor_Experience")
        db.execSQL("DROP TABLE IF EXISTS TuitionPosts")
        db.execSQL("DROP TABLE IF EXISTS Messages")
        db.execSQL("DROP TABLE IF EXISTS ChatList")
        db.execSQL("DROP TABLE IF EXISTS Reviews")
        onCreate(db)
    }
}
