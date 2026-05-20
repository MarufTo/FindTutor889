package com.example.findtutor.Activity

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.findtutor.Activity.PostDetailsActivity
import com.example.findtutor.Adapter.ReviewAdapter
import com.example.findtutor.Class.ImageStorageManager
import com.example.findtutor.Class.PrefManager
import com.example.findtutor.Model.Review
import com.example.findtutor.Model.Tutor
import com.example.findtutor.Model.User
import com.example.findtutor.R
import com.example.findtutor.ViewModel.ProfileViewModel
import com.example.findtutor.ViewModel.ReviewViewModel
import com.example.findtutor.ViewModel.TutorDetailsViewModel
import com.example.findtutor.databinding.ActivityTutorDetailsBinding
import kotlin.getValue

class TutorDetailsActivity : AppCompatActivity() {
    lateinit var binding: ActivityTutorDetailsBinding
    private lateinit var tutorDetailsViewModel: TutorDetailsViewModel
    private lateinit var reviewViewModel: ReviewViewModel
    var tutorId: Int  = 0
    lateinit var user : User
    lateinit var tutor : Tutor
    var givenRating = 0
    lateinit var adapter : ReviewAdapter


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTutorDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        tutorDetailsViewModel = ViewModelProvider(this)[TutorDetailsViewModel::class.java]
        reviewViewModel = ViewModelProvider(this)[ReviewViewModel::class.java]


        tutorId = intent.getIntExtra("tutorId",0)

        setUserData()
        setRatingIcon(0)

        binding.one.setOnClickListener {
            givenRating = 1
            setRatingIcon(1) }
        binding.two.setOnClickListener {  givenRating = 2
            setRatingIcon(2) }
        binding.three.setOnClickListener { givenRating = 3
            setRatingIcon(3) }
        binding.four.setOnClickListener { givenRating = 4
            setRatingIcon(4) }
        binding.five.setOnClickListener { givenRating = 5
            setRatingIcon(5) }

        binding.btnSubmitReview.setOnClickListener {
            saveReview()
        }

        binding.btnCall.setOnClickListener {
            makeCall()
        }

        binding.btnMessage.setOnClickListener {
            var intent = Intent(this@TutorDetailsActivity, MessageActivity::class.java)
            intent.putExtra("opponent_id", user.getUserId())
            startActivity(intent)
        }


        reviewViewModel.reviews.observe(this) { reviewsList ->
            adapter = ReviewAdapter(reviewsList)
            binding.recyclerView.layoutManager = LinearLayoutManager(this)
            binding.recyclerView.adapter = adapter
        }



        reviewViewModel.loadReviewsByTutorId(tutorId)


    }


    private fun makeCall() {
        val intent = Intent(Intent.ACTION_DIAL)
        intent.data = Uri.parse("tel:${user.getPhone()}")
        startActivity(intent)
    }

    private fun saveReview() {
        var reviewTxt = binding.review.text.toString()

        if(givenRating==0){
            Toast.makeText(this@TutorDetailsActivity, "Please give rating", Toast.LENGTH_LONG).show()
            return
        }

        var user2 = PrefManager.getUserData(this)
        val review = Review()
        review.setTutorId(tutorId)
        review.setStudentName(user2!!.getFullName())
        review.setRating(givenRating)
        review.setComment(reviewTxt)
        review.setCreatedAt(System.currentTimeMillis())


        val totalReview: Int = tutor.getTotalReview() ?: 0
        val rating: Double = tutor.getRating() ?: 0.0

        var updateRating : Double = (((totalReview * rating) + givenRating)/(totalReview+1)).toDouble()

        tutor.setTotalReview(totalReview+1)
        tutor.setRating(updateRating)


        val success = reviewViewModel.insertReview(review,tutor)

        if (success) {
            Toast.makeText(this@TutorDetailsActivity, "Review submitted", Toast.LENGTH_LONG).show()
            binding.review.text?.clear()
            setRatingIcon(0)
            setUserData()
            givenRating = 0
            reviewViewModel.loadReviewsByTutorId(tutorId)

        } else {
            Toast.makeText(this@TutorDetailsActivity, "Failed to submit review", Toast.LENGTH_LONG).show()
        }



    }


    private fun setRatingIcon(n: Int) {
        binding.one.setImageResource(R.drawable.ic_star_gray)
        binding.two.setImageResource(R.drawable.ic_star_gray)
        binding.three.setImageResource(R.drawable.ic_star_gray)
        binding.four.setImageResource(R.drawable.ic_star_gray)
        binding.five.setImageResource(R.drawable.ic_star_gray)



        if(n>=1) binding.one.setImageResource(R.drawable.ic_star_color)
        if(n>=2) binding.two.setImageResource(R.drawable.ic_star_color)
        if(n>=3) binding.three.setImageResource(R.drawable.ic_star_color)
        if(n>=4) binding.four.setImageResource(R.drawable.ic_star_color)
        if(n>=5) binding.five.setImageResource(R.drawable.ic_star_color)





    }

    private fun setUserData() {
        user = tutorDetailsViewModel.getSingleUser(tutorId)!!
        tutor = tutorDetailsViewModel.loadTutorByTutorId(user.getUserId()!!.toInt())!!

        binding.name.text = user.getFullName()
        binding.location.text = tutor.getArea()+", "+ tutor.getThana()+", "+tutor.getDistrict()+", "+tutor.getDivision()
        binding.totalStudents.text = tutor.getTotalStudents().toString()
        binding.yearExperience.text = tutor.getYearOfExperience().toString()

        val rating = tutor.getRating() ?: 0.0
        binding.rating.text = String.format("%.1f", rating)
        binding.rating2.text = String.format("%.1f", rating)
        binding.numberOfReview.text = tutor.getTotalReview().toString()
        binding.review2.text =  "out of 5    .   ${tutor.getTotalReview().toString()} Reviews"
        binding.bio.text = tutor.getBio().toString()
        binding.tutionSubjects.text = tutor.getTutionSubjects().toString()
        binding.preferableClasses.text = tutor.getPreferableClasses().toString()
        binding.email.text = user.getEmail().toString()
        binding.skills.text = tutor.getSkills().toString()


        if(user.getProfilePic()==""){
            binding.profilePic.setImageResource(R.drawable.ic_profile)
        }else{
            ImageStorageManager.loadImageFromStorage(user.getProfilePic().toString(), binding.profilePic)
        }

        setEducationAndExperienceData()
    }

    private fun setEducationAndExperienceData() {
        val (education, hasEducation) = tutorDetailsViewModel.getFirstTutorEducation(tutorId)
        val (experience, hasExperience) = tutorDetailsViewModel.getFirstTutorExperience(tutorId)
        if (hasEducation) {
            binding.school.text = education!!.school
            binding.subjects.text = education!!.subjects
            binding.year1.text = education!!.year.toString()

        } else {
            binding.layoutEducation.visibility = View.GONE
        }

        if (hasExperience) {
            binding.title.text = experience!!.title
            binding.description.text = experience!!.description
            binding.year2.text = experience!!.year.toString()

        } else {
            binding.layoutExperience.visibility = View.GONE
        }

    }
}