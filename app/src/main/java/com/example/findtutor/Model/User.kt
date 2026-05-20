package com.example.findtutor.Model

class User(
    private var userId: Int? = null,
    private var fullName: String? = null,
    private var email: String? = null,
    private var phone: String? = null,
    private var password: String? = null,
    private var role: String? = null, // student / tutor / admin
    private var profilePic: String? = null
) {

    // Getters
    fun getUserId(): Int? = userId
    fun getFullName(): String? = fullName
    fun getEmail(): String? = email
    fun getPhone(): String? = phone
    fun getPassword(): String? = password
    fun getRole(): String? = role
    fun getProfilePic(): String? = profilePic

    // Setters
    fun setUserId(id: Int?) { this.userId = id }
    fun setFullName(name: String?) { this.fullName = name }
    fun setEmail(email: String?) { this.email = email }
    fun setPhone(phone: String?) { this.phone = phone }
    fun setPassword(password: String?) { this.password = password }
    fun setRole(role: String?) { this.role = role }
    fun setProfilePic(profilePic: String?) { this.profilePic = profilePic }
}
