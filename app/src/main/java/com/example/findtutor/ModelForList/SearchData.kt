package com.example.findtutor.ModelForList

data class SearchData(
    var gender: String = "",
    var curriculumType: String = "",
    var division: String = "",
    var district: String = "",
    var thana: String = "",
    var minSalary: Double = 0.0,
    var maxSalary: Double = 100000.0
)