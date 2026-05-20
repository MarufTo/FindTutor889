package com.example.findtutor.Model

class Tutor(
    private var tutorId: Int? = null,
    private var dob: String? = null,
    private var gender: String? = null,
    private var division: String? = null,
    private var district: String? = null,
    private var thana: String? = null,
    private var area: String? = null,
    private var bio: String? = null,
    private var tutionSubjects: String? = null,
    private var preferableClasses: String? = null,
    private var salary: String? = null,
    private var totalStudents: String? = null,
    private var yearOfExperience: String? = null,
    private var skills: String? = null,
    private var qualification: String? = null,
    private var status: String? = null,
    private var rating: Double? = null,
    private var totalReview: Int? = null
) {

    // Getters
    fun getTutorId(): Int? = tutorId
    fun getDob(): String? = dob
    fun getGender(): String? = gender
    fun getDivision(): String? = division
    fun getDistrict(): String? = district
    fun getThana(): String? = thana
    fun getArea(): String? = area
    fun getBio(): String? = bio
    fun getTutionSubjects(): String? = tutionSubjects
    fun getPreferableClasses(): String? = preferableClasses
    fun getSalary(): String? = salary
    fun getTotalStudents(): String? = totalStudents
    fun getYearOfExperience(): String? = yearOfExperience
    fun getSkills(): String? = skills
    fun getQualification(): String? = qualification
    fun getStatus(): String? = status
    fun getRating(): Double? = rating
    fun getTotalReview(): Int? = totalReview

    // Setters
    fun setTutorId(id: Int?) { this.tutorId = id }
    fun setDob(dob: String?) { this.dob = dob }
    fun setGender(gender: String?) { this.gender = gender }
    fun setDivision(division: String?) { this.division = division }
    fun setDistrict(district: String?) { this.district = district }
    fun setThana(thana: String?) { this.thana = thana }
    fun setArea(area: String?) { this.area = area }
    fun setBio(bio: String?) { this.bio = bio }
    fun setTutionSubjects(subjects: String?) { this.tutionSubjects = subjects }
    fun setPreferableClasses(classes: String?) { this.preferableClasses = classes }
    fun setSalary(salary: String?) { this.salary = salary }
    fun setTotalStudents(total: String?) { this.totalStudents = total }
    fun setYearOfExperience(years: String?) { this.yearOfExperience = years }
    fun setSkills(skills: String?) { this.skills = skills }
    fun setQualification(qualification: String?) { this.qualification = qualification }
    fun setStatus(status: String?) { this.status = status }
    fun setRating(rating: Double?) { this.rating = rating }
    fun setTotalReview(totalReview: Int?) { this.totalReview = totalReview }
}
