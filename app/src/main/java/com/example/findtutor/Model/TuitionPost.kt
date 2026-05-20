package com.example.findtutor.Model


class TuitionPost(
            private var postId: Int? = null,
            private var posterId: Int? = null,
            private var title: String? = null,
            private var description: String? = null,
            private var tutorGender: String? = null,
            private var phone: String? = null,
            private var curriculumType: String? = null,
            private var salary: Double? = null,
            private var division: String? = null,
            private var district: String? = null,
            private var thana: String? = null,
            private var area: String? = null,
            private var status: String? = null,
            private var createdAt: Long = System.currentTimeMillis()
) {

    // Getters and Setters
    fun getPostId() = postId
    fun setPostId(id: Int) { this.postId = id }

    fun getPosterId() = posterId
    fun setPosterId(id: Int) { this.posterId = id }

    fun getTitle() = title
    fun setTitle(title: String) { this.title = title }

    fun getDescription() = description
    fun setDescription(desc: String) { this.description = desc }

    fun getTutorGender() = tutorGender
    fun setTutorGender(gender: String) { this.tutorGender = gender }

    fun getPhone() = phone
    fun setPhone(phone: String) { this.phone = phone }

    fun getCurriculumType() = curriculumType
    fun setCurriculumType(type: String) { this.curriculumType = type }

    fun getBudget() = salary
    fun setBudget(budget: Double) { this.salary = budget }

    fun getDivision() = division
    fun setDivision(div: String) { this.division = div }

    fun getDistrict() = district
    fun setDistrict(dist: String) { this.district = dist }

    fun getThana() = thana
    fun setThana(thana: String) { this.thana = thana }

    fun getArea() = area
    fun setArea(area: String) { this.area = area }

    fun getStatus() = status
    fun setStatus(status: String) { this.status = status }

    fun getCreatedAt() = createdAt
    fun setCreatedAt(date: Long) { this.createdAt = date }
}
