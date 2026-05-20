package com.example.findtutor.Activity

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.findtutor.Class.LocationDialog
import com.example.findtutor.Class.PrefManager
import com.example.findtutor.Model.TuitionPost
import com.example.findtutor.ViewModel.TuitionPostViewModel
import com.example.findtutor.databinding.ActivityAddTutionPostBinding

class AddTutionPostActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddTutionPostBinding
    private val viewModel: TuitionPostViewModel by viewModels()

    private var division: String = ""
    private var district: String = ""
    private var thana: String = ""
    private var area: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddTutionPostBinding.inflate(layoutInflater)
        setContentView(binding.root)
        Init()

        binding.back.setOnClickListener { finish() }

        setSpinnerValue()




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

        // Observe result
        viewModel.addPostResult.observe(this) { message ->
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
            if(message=="Post Created Successfully"){
                finish()
            }
        }

        // Save button
        binding.btnsave.setOnClickListener {
            var user = PrefManager.getUserData(this)
            val post = TuitionPost().apply {
                setPosterId(user!!.getUserId()!!.toInt())
                setTitle(binding.title.text.toString())
                setDescription(binding.largeEditText.text.toString())
                setTutorGender(binding.gender.selectedItem.toString())
                setPhone(binding.phone.text.toString())
                setCurriculumType(binding.curriculumType.selectedItem.toString())
                setBudget(binding.salary.text.toString().toDoubleOrNull() ?: 0.0)
                setDivision(division)
                setDistrict(district)
                setThana(thana)
                setArea(area)
            }

            viewModel.addPost(post)
        }
    }

    private fun setSpinnerValue() {
        val genderList = listOf("All", "Male", "Female")
        val genderAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, genderList)
        genderAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.gender.adapter = genderAdapter

        val curriculumList = listOf("Bengali-Medium", "Madrasa-Medium", "English-Version", "English-Cambridge")
        val curriculumAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, curriculumList)
        curriculumAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.curriculumType.adapter = curriculumAdapter
    }

    private fun Init() {
        var user = PrefManager.getUserData(this)
        binding.name.text = user!!.getFullName()
        binding.email.text = user!!.getEmail()

    }

    private fun addPost(){
            var user = PrefManager.getUserData(this)
            val post = TuitionPost().apply {
                setPosterId(user!!.getUserId()!!.toInt())
                setTitle(binding.title.text.toString())
                setDescription(binding.largeEditText.text.toString())
                setTutorGender(binding.gender.selectedItem.toString())
                setPhone(binding.phone.text.toString())
                setCurriculumType(binding.curriculumType.selectedItem.toString())
                setBudget(binding.salary.text.toString().toDoubleOrNull() ?: 0.0)
                setDivision(division)
                setDistrict(district)
                setThana(thana)
                setArea(area)
            }
            viewModel.addPost(post)
    }




}
