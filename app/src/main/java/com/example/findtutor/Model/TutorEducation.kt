package com.example.findtutor.Model

data class TutorEducation(
    var id: Int? = null,          // Unique ID for each education record
    var tutorId: Int? = null,
    var school: String? = null,
    var subjects: String? = null,
    var year: Int? = null
)