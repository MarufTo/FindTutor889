package com.example.findtutor.Model

data class TutorExperience(
    var id: Int? = null,          // Unique ID for each experience record
    var tutorId: Int? = null,
    var title: String? = null,
    var description: String? = null,
    var year: Int? = null
)