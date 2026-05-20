package com.example.findtutor.Fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.findtutor.Adapter.TuitionPostAdapter
import com.example.findtutor.Model.TuitionPost
import com.example.findtutor.ViewModel.TuitionPostViewModel
import com.example.findtutor.databinding.FragmentHomeBinding
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.transition.Visibility
import com.example.findtutor.Activity.NavigationActivity
import com.example.findtutor.Activity.TutorDetailsActivity
import com.example.findtutor.Adapter.TutorAdapter
import com.example.findtutor.Class.LocationDialog
import com.example.findtutor.ModelForList.SearchData
import com.example.findtutor.R
import com.example.findtutor.ViewModel.TutorViewModel

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var tutionPostViewModel: TuitionPostViewModel
    private lateinit var tutorViewModel: TutorViewModel
    private lateinit var tutionPostAdapter: TuitionPostAdapter
    private lateinit var tutorAdapter: TutorAdapter
    private var search  = SearchData("","","","","",0.0,100000.0)

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        tutionPostViewModel = ViewModelProvider(this)[TuitionPostViewModel::class.java]
        tutorViewModel = ViewModelProvider(this)[TutorViewModel::class.java]

        setButtonDesign("post")


        binding.searchDialog.visibility = View.GONE
        binding.main.visibility = View.VISIBLE
        binding.close.setOnClickListener {
            binding.searchDialog.visibility = View.GONE
            binding.main.visibility = View.VISIBLE
        }
        binding.btnFilter.setOnClickListener {
            binding.searchDialog.visibility = View.VISIBLE
            binding.main.visibility = View.GONE
        }
        binding.genderAll.setOnClickListener {
            setGenderItem(binding.genderAll,"")
        }
        binding.genderMale.setOnClickListener {
            setGenderItem(binding.genderMale,"Male")
        }
        binding.genderFemale.setOnClickListener {
            setGenderItem(binding.genderFemale,"Female")
        }
        binding.genderBoth.setOnClickListener {
            setGenderItem(binding.genderBoth,"All")
        }
        binding.currAll.setOnClickListener {
            setCurriculamItem(binding.currAll, "")
        }
        binding.currBengali.setOnClickListener {
            setCurriculamItem(binding.currBengali, "Bengali-Medium")
        }
        binding.currMadrasha.setOnClickListener {
            setCurriculamItem(binding.currMadrasha, "Madrasa-Medium")
        }
        binding.currVersion.setOnClickListener {
            setCurriculamItem(binding.currVersion, "English-Version")
        }
        binding.currCambridge.setOnClickListener {
            setCurriculamItem(binding.currCambridge, "English-Cambridge")
        }
        binding.btnApply.setOnClickListener {
            applySearch()
        }
        binding.btnClear.setOnClickListener {
            applyClear()
        }
        binding.btnLocation.setOnClickListener {
            showLocationDialog()
        }


        binding.layoutPost.setOnClickListener {
            setButtonDesign("post")
        }
        binding.layoutTutor.setOnClickListener {
            setButtonDesign("tutor")
        }



        binding.menu.setOnClickListener {
            startActivity(Intent(requireContext(), NavigationActivity::class.java))
        }

        setupRecyclerView()
        observeData()


        tutionPostViewModel.loadAllPost(search)
        tutorViewModel.loadAllTutors()

        return binding.root
    }

    private fun setButtonDesign(button: kotlin.String) {
        if(button=="post"){
            binding.layoutPost.backgroundTintList = ContextCompat.getColorStateList(requireContext(), R.color.base_color)
            binding.textPost.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))
            binding.iconPost.setImageResource(R.drawable.ic_post_white)


            binding.layoutTutor.backgroundTintList = null
            binding.textTutor.setTextColor(ContextCompat.getColor(requireContext(), R.color.button_text))
            binding.iconTutor.setImageResource(R.drawable.ic_tutors_black)

            binding.recyclerViewPost.visibility = View.VISIBLE
            binding.recyclerViewTutor.visibility = View.GONE
        }else{
            binding.layoutPost.backgroundTintList = null
            binding.textPost.setTextColor(ContextCompat.getColor(requireContext(), R.color.button_text))
            binding.iconPost.setImageResource(R.drawable.ic_post_black)


            binding.layoutTutor.backgroundTintList = ContextCompat.getColorStateList(requireContext(), R.color.base_color)
            binding.textTutor.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))
            binding.iconTutor.setImageResource(R.drawable.ic_tutors_white)

            binding.recyclerViewPost.visibility = View.GONE
            binding.recyclerViewTutor.visibility = View.VISIBLE
        }


    }

    private fun showLocationDialog() {

            val dialog = LocationDialog(requireContext()){ div, dist, th, ar ->
                search.division = div
                search.district = dist
                search.thana = th


                tutionPostViewModel.loadAllPost(search)

            }
            dialog.show()


    }
    private fun applyClear() {
        search.gender = ""
        search.curriculumType = ""
        search.division = ""
        search.district = ""
        search.thana = ""
        search.minSalary = 0.0
        search.maxSalary = 100000.0

        setGenderItem(binding.genderAll,"")
        setCurriculamItem(binding.currAll,"")
        binding.minSalary.setText("0")
        binding.maxSalary.setText("100000")

        tutionPostViewModel.loadAllPost(search)

        binding.searchDialog.visibility = View.GONE
        binding.main.visibility = View.VISIBLE
    }
    private fun applySearch(){
        search.minSalary = binding.minSalary.text.toString().toDoubleOrNull() ?: 0.0
        search.maxSalary = binding.maxSalary.text.toString().toDoubleOrNull() ?: 100000.0
        tutionPostViewModel.loadAllPost(search)
        binding.searchDialog.visibility = View.GONE
        binding.main.visibility = View.VISIBLE
    }
    private fun setGenderItem(view: TextView, gen: String){
        binding.genderAll.setBackgroundResource(R.drawable.unselected_button_bg)
        binding.genderMale.setBackgroundResource(R.drawable.unselected_button_bg)
        binding.genderFemale.setBackgroundResource(R.drawable.unselected_button_bg)
        binding.genderBoth.setBackgroundResource(R.drawable.unselected_button_bg)
        view.setBackgroundResource(R.drawable.selected_button_bg)
        search.gender = gen
    }
    private fun setCurriculamItem(view: TextView, curr2: String){
        binding.currAll.setBackgroundResource(R.drawable.unselected_button_bg)
        binding.currBengali.setBackgroundResource(R.drawable.unselected_button_bg)
        binding.currMadrasha.setBackgroundResource(R.drawable.unselected_button_bg)
        binding.currVersion.setBackgroundResource(R.drawable.unselected_button_bg)
        binding.currCambridge.setBackgroundResource(R.drawable.unselected_button_bg)
        view.setBackgroundResource(R.drawable.selected_button_bg)
        search.curriculumType = curr2
    }

    private fun setupRecyclerView() {

        tutorAdapter = TutorAdapter(listOf()) { tutor ->
            var intent = Intent(requireContext(), TutorDetailsActivity::class.java)
            intent.putExtra("tutorId", tutor.tutorId)
            startActivity(intent)
        }

        val spanCount = 2
        binding.recyclerViewTutor.layoutManager = GridLayoutManager(requireContext(), spanCount)
        binding.recyclerViewTutor.adapter = tutorAdapter


        tutionPostAdapter = TuitionPostAdapter(requireContext(),listOf())
        binding.recyclerViewPost.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerViewPost.adapter = tutionPostAdapter
    }

    private fun observeData() {
        tutorViewModel.tutorList.observe(viewLifecycleOwner) { list ->
            tutorAdapter.submitList(list)
        }


        tutionPostViewModel.postsLiveData.observe(viewLifecycleOwner) { posts ->
            tutionPostAdapter = TuitionPostAdapter(requireContext(),posts)
            binding.recyclerViewPost.adapter = tutionPostAdapter
        }
    }

    override fun onResume() {
        super.onResume()
        tutionPostViewModel.loadAllPost(search)
        tutorViewModel.loadAllTutors()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
