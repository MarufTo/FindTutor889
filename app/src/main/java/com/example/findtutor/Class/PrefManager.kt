package com.example.findtutor.Class

import com.example.findtutor.Model.User

object PrefManager {
    private const val PREF_NAME = "find_tutor_prefs"
    private const val KEY_IS_LOGGED_IN = "is_logged_in"
    private const val KEY_EMAIL = "email"
    private const val KEY_ID = "id"
    private const val KEY_NAME = "name"
    private const val KEY_FIRST_TIME = "is_first_time"

    fun setLoggedIn(context: android.content.Context, user: User) {
        val pref = context.getSharedPreferences(PREF_NAME, android.content.Context.MODE_PRIVATE)
        pref.edit().putBoolean(KEY_IS_LOGGED_IN, true).putString(KEY_EMAIL, user.getEmail()).putString(KEY_NAME, user.getFullName()).putInt(KEY_ID, user.getUserId()!!.toInt()).apply()
    }

    fun isLoggedIn(context: android.content.Context): Boolean {
        val pref = context.getSharedPreferences(PREF_NAME, android.content.Context.MODE_PRIVATE)
        return pref.getBoolean(KEY_IS_LOGGED_IN, false)
    }

    fun logout(context: android.content.Context) {
        val pref = context.getSharedPreferences(PREF_NAME, android.content.Context.MODE_PRIVATE)
        pref.edit().clear().apply()
    }

    fun getUserData(context: android.content.Context): User? {
        val pref = context.getSharedPreferences(PREF_NAME, android.content.Context.MODE_PRIVATE)
        val isLoggedIn = pref.getBoolean(KEY_IS_LOGGED_IN, false)
        if (!isLoggedIn) return null

        val id = pref.getInt(KEY_ID, -1)
        val name = pref.getString(KEY_NAME, null)
        val email = pref.getString(KEY_EMAIL, null)

        if (id == -1 || name == null || email == null) return null

        return User(
            userId = id,
            fullName = name,
            email = email,
            phone = "",
            password = "",
            role = "",
        )
    }

    fun isFirstTime(context: android.content.Context): Boolean {
        val pref = context.getSharedPreferences(PREF_NAME, android.content.Context.MODE_PRIVATE)
        val isFirstTime = pref.getBoolean(KEY_FIRST_TIME, true) // default true
        if (isFirstTime) {
            pref.edit().putBoolean(KEY_FIRST_TIME, false).apply() // set false after first check
        }
        return isFirstTime
    }

}
