package com.example.findtutor.Activity

import android.app.Activity
import android.app.DatePickerDialog
import android.content.Intent
import android.graphics.drawable.BitmapDrawable
import android.icu.util.Calendar
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.findtutor.Adapter.TuitionPostAdapter
import com.example.findtutor.Adapter.TutorEducationAdapter
import com.example.findtutor.Adapter.TutorExperienceAdapter
import com.example.findtutor.Class.ImageStorageManager
import com.example.findtutor.Class.LocationDialog
import com.example.findtutor.Class.PrefManager
import com.example.findtutor.Model.Tutor
import com.example.findtutor.Model.TutorEducation
import com.example.findtutor.Model.TutorExperience
import com.example.findtutor.Model.User
import com.example.findtutor.R
import com.example.findtutor.ViewModel.ProfileViewModel
import com.example.findtutor.ViewModel.TuitionPostViewModel
import com.example.findtutor.databinding.ActivityProfileBinding
import kotlin.getValue

class ProfileActivity : AppCompatActivity() {
    lateinit var binding: ActivityProfileBinding
    private val viewModel: ProfileViewModel by viewModels()
    private var selectedImageUri: Uri? = null
    private var savedImagePath: String? = null
    lateinit var user : User
    var isStudentMode : Boolean = true
    var isChangeImage : Boolean = false

    private var division: String = ""
    private var district: String = ""
    private var thana: String = ""
    private var area: String = ""

    private lateinit var educationAdapter: TutorEducationAdapter
    private lateinit var experienceAdapter: TutorExperienceAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSpinnerValue()
        setRecyclerview()
        setUserData()

        binding.becomeTutor.setOnClickListener {
            if(isStudentMode==true){
                binding.personalInfo.visibility = View.VISIBLE
                binding.personalInfo2.visibility = View.VISIBLE
                binding.layoutTutor.visibility = View.VISIBLE
                isStudentMode = false
                binding.becomeTutor.text = "Stay as Student"
            }else{
                binding.personalInfo.visibility = View.GONE
                binding.personalInfo2.visibility = View.GONE
                binding.layoutTutor.visibility = View.GONE
                isStudentMode = true
                binding.becomeTutor.text = "Become a Tutor"
            }
        }

        binding.back.setOnClickListener { finish() }


        binding.location.setOnClickListener {
            val dialog = LocationDialog(this){ div, dist, th, ar ->
                division = div
                district = dist
                thana = th
                area = ar
                binding.location.text = "$div, $dist, $th, $ar"
            }
            dialog.show()
        }


        binding.dob.setOnClickListener {
            showDatePicker()
        }


        binding.btnsave.setOnClickListener {
            if(isStudentMode){
                saveUserData()
            }else{
                saveTutorData()
            }
        }


        binding.profilePicEdit.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK)
            intent.type = "image/*"
            startActivityForResult(intent, 100)
        }

        binding.addEducation.setOnClickListener {
            showAddEducationDialog()
        }

        binding.addExperience.setOnClickListener {
            showAddExperienceDialog()
        }




        viewModel.tutorEducationList.observe(this) { list ->
            educationAdapter.updateList(list)
        }

        viewModel.tutorExperienceList.observe(this) { list ->
            experienceAdapter.updateList(list)
        }


        viewModel.loadTutorEducation(user.getUserId()!!.toInt())
        viewModel.loadTutorExperience(user.getUserId()!!.toInt())



    }

    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(this, { _, selectedYear, selectedMonth, selectedDay ->
            val formattedDate = String.format("%02d-%02d-%04d", selectedDay, selectedMonth + 1, selectedYear)
            binding.dob.text = formattedDate
        }, year, month, day)
        datePickerDialog.show()
    }

    private fun showAddEducationDialog() {
        // Inflate dialog layout
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_education, null)
        val dialog = android.app.AlertDialog.Builder(this)
            .setView(dialogView)
            .create()

        val schoolEdit = dialogView.findViewById<EditText>(R.id.school)
        val subjectsEdit = dialogView.findViewById<EditText>(R.id.subjects)
        val yearEdit = dialogView.findViewById<EditText>(R.id.year)
        val btnOk = dialogView.findViewById<AppCompatButton>(R.id.btnOk)
        val btnCancel = dialogView.findViewById<AppCompatButton>(R.id.btnCancel)

        btnCancel.setOnClickListener { dialog.dismiss() }

        btnOk.setOnClickListener {
            val school = schoolEdit.text.toString().trim()
            val subjects = subjectsEdit.text.toString().trim()
            val year = yearEdit.text.toString().toIntOrNull()

            // Validation
            if (school.isEmpty()) {
                schoolEdit.error = "School is required"
                return@setOnClickListener
            }
            if (subjects.isEmpty()) {
                subjectsEdit.error = "Subjects is required"
                return@setOnClickListener
            }
            if (year == null) {
                yearEdit.error = "Valid year is required"
                return@setOnClickListener
            }

            // Create TutorEducation object
            val newEducation = TutorEducation(
                tutorId = user.getUserId(), // set current tutorId
                school = school,
                subjects = subjects,
                year = year
            )
            viewModel.insertTutorEducation(newEducation)
            dialog.dismiss()
        }

        dialog.show()
    }

    private fun showAddExperienceDialog() {
        // Inflate dialog layout
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_experience, null)
        val dialog = android.app.AlertDialog.Builder(this)
            .setView(dialogView)
            .create()

        val titleEdit = dialogView.findViewById<EditText>(R.id.title)
        val descriptionEdit = dialogView.findViewById<EditText>(R.id.description)
        val yearEdit = dialogView.findViewById<EditText>(R.id.year)
        val btnOk = dialogView.findViewById<AppCompatButton>(R.id.btnOk)
        val btnCancel = dialogView.findViewById<AppCompatButton>(R.id.btnCancel)

        btnCancel.setOnClickListener { dialog.dismiss() }

        btnOk.setOnClickListener {
            val title = titleEdit.text.toString().trim()
            val description = descriptionEdit.text.toString().trim()
            val year = yearEdit.text.toString().toIntOrNull()

            // Validation
            if (title.isEmpty()) {
                titleEdit.error = "Title is required"
                return@setOnClickListener
            }
            if (description.isEmpty()) {
                descriptionEdit.error = "Description is required"
                return@setOnClickListener
            }
            if (year == null) {
                yearEdit.error = "Valid year is required"
                return@setOnClickListener
            }

            // Create TutorEducation object
            val newExperience = TutorExperience(
                tutorId = user.getUserId(), // set current tutorId
                title = title,
                description = description,
                year = year
            )
            viewModel.insertTutorExperience(newExperience)
            dialog.dismiss()
        }

        dialog.show()
    }


    private fun setRecyclerview() {
        educationAdapter = TutorEducationAdapter(listOf()){ tutorEducation ->
            viewModel.deleteTutorEducation(tutorEducation.id!!.toInt())
            Toast.makeText(this, "Delete ${tutorEducation.school}", Toast.LENGTH_SHORT).show()
        }
        binding.recyclerViewEducation.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewEducation.adapter = educationAdapter

        experienceAdapter = TutorExperienceAdapter(listOf()){ tutorExp ->
            viewModel.deleteTutorExperience(tutorExp.id!!.toInt())
            Toast.makeText(this, "Delete ${tutorExp.title}", Toast.LENGTH_SHORT).show()
        }

        binding.recyclerViewExperience.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewExperience.adapter = experienceAdapter
    }

    private fun saveUserData(){
        user.setFullName(binding.name.text.toString())
        user.setEmail(binding.email.text.toString())
        user.setPhone(binding.phone.text.toString())
        var isDelete : Boolean = false
        var deleteImagePath = ""

        if(isChangeImage){
            if(user.getProfilePic()!=""){
                isDelete = true
                deleteImagePath = user.getProfilePic().toString()

            }
            val bitmap = (binding.profilePic.drawable as BitmapDrawable).bitmap
            savedImagePath  = ImageStorageManager.saveImageToInternalStorage(bitmap,this)
            user.setProfilePic(savedImagePath)
        }

       var result =  viewModel.updateUser(user)
        Toast.makeText(this@ProfileActivity, result, Toast.LENGTH_LONG).show()
        if(result=="User updated successfully"){
            if(isDelete){
                ImageStorageManager.deleteImageFromStorage(deleteImagePath)
            }
            finish()
        }



    }

    private fun saveTutorData(){
        var tutor = Tutor()
        tutor.setTutorId(user.getUserId())
        tutor.setDob(binding.dob.text.toString())
        tutor.setGender(binding.gender.selectedItem.toString())
        tutor.setDivision(division)
        tutor.setDistrict(district)
        tutor.setThana(thana)
        tutor.setArea(area)
        tutor.setBio(binding.bio.text.toString())
        tutor.setTutionSubjects(binding.tutionSubjects.text.toString())
        tutor.setPreferableClasses(binding.preferableClasses.text.toString())
        tutor.setSalary(binding.salary.text.toString())
        tutor.setTotalStudents(binding.totalStudents.text.toString())
        tutor.setYearOfExperience(binding.yearOfExperience.text.toString())
        tutor.setSkills(binding.skills.text.toString())
        tutor.setStatus("active")

        if(user.getRole()=="student"){
            var result = viewModel.insertTutor(tutor)
            if(result=="Tutor inserted successfully"){
                user.setRole("teacher")
                saveUserData()
            }else{
                Toast.makeText(this@ProfileActivity, result, Toast.LENGTH_LONG).show()
            }
        }else{
            var result = viewModel.updateTutor(tutor)
            if(result=="Tutor updated successfully"){
                saveUserData()
            }else{
                Toast.makeText(this@ProfileActivity, result, Toast.LENGTH_LONG).show()
            }
        }

    }

    private fun setSpinnerValue() {
        val genderList = listOf("Select Gender", "Male", "Female")
        val genderAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, genderList)
        genderAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.gender.adapter = genderAdapter


    }

    private fun setUserData() {
         user = PrefManager.getUserData(this)!!
         user = viewModel.getSingleUser(user.getUserId()!!.toInt())!!
        
         binding.name.setText(user.getFullName())
         binding.email.setText(user.getEmail())
         binding.phone.setText(user.getPhone())
        
        if(user.getProfilePic()==""){
            binding.profilePic.setImageResource(R.drawable.ic_profile)
        }else{
            ImageStorageManager.loadImageFromStorage(user.getProfilePic().toString(), binding.profilePic)
        }

        if(user.getRole()=="student"){
            binding.personalInfo.visibility = View.GONE
            binding.personalInfo2.visibility = View.GONE
            binding.layoutTutor.visibility = View.GONE
        }else{
            binding.becomeTutor.visibility = View.GONE
            isStudentMode = false
            setTutorData()
        }
        
       
    }

    private fun setTutorData() {
        val tutor = viewModel.loadTutorByTutorId(user.getUserId()!!.toInt())
        tutor?.let {

            division = it.getDivision().toString()
            district = it.getDistrict().toString()
            thana = it.getThana().toString()
            area = it.getArea().toString()

            val genderList = listOf("Select Gender", "Male", "Female")
            val genderIndex = genderList.indexOf(it.getGender())
            if (genderIndex >= 0) {
                binding.gender.setSelection(genderIndex)
            }

            binding.dob.text = it.getDob()
            binding.bio.setText(it.getBio())
            binding.tutionSubjects.setText(it.getTutionSubjects())
            binding.preferableClasses.setText(it.getPreferableClasses())
            binding.salary.setText(it.getSalary().toString())
            binding.totalStudents.setText(it.getTotalStudents().toString())
            binding.yearOfExperience.setText(it.getYearOfExperience().toString())
            binding.skills.setText(it.getSkills())
            binding.location.setText("${division}, ${district}, ${thana}, ${area}")



        }
    }




    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 100 && resultCode == Activity.RESULT_OK) {
            selectedImageUri = data?.data
            binding.profilePic.setImageURI(selectedImageUri)
            isChangeImage = true
        }
    }
}