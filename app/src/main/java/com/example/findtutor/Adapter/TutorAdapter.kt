package com.example.findtutor.Adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.findtutor.ModelForList.TutorForList
import com.example.findtutor.R
import com.bumptech.glide.Glide
import com.example.findtutor.Class.ImageStorageManager
import kotlin.math.round

class TutorAdapter(
    private var tutorList: List<TutorForList>,
    private val onItemClick: (TutorForList) -> Unit  // Click listener
) : RecyclerView.Adapter<TutorAdapter.TutorViewHolder>() {

    inner class TutorViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val profilePic: ImageView = itemView.findViewById(R.id.profilePic)
        val name: TextView = itemView.findViewById(R.id.name)
        val subject: TextView = itemView.findViewById(R.id.subject)
        val school: TextView = itemView.findViewById(R.id.school)
        val one: ImageView = itemView.findViewById(R.id.one)
        val two: ImageView = itemView.findViewById(R.id.two)
        val three: ImageView = itemView.findViewById(R.id.three)
        val four: ImageView = itemView.findViewById(R.id.four)
        val five: ImageView = itemView.findViewById(R.id.five)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TutorViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tutor, parent, false)
        return TutorViewHolder(view)
    }

    override fun onBindViewHolder(holder: TutorViewHolder, position: Int) {
        val tutor = tutorList[position]

        holder.name.text = tutor.fullName ?: "Unknown"
        holder.subject.text = tutor.subjects ?: "-"
        holder.school.text = tutor.school ?: "-"

        if(tutor.profilePic==""){
            holder.profilePic.setImageResource(R.drawable.ic_profile)
        }else{
            ImageStorageManager.loadImageFromStorage(tutor.profilePic.toString(),holder.profilePic)
        }

        // Handle rating stars dynamically if needed
        val ratingDouble = tutor.rating ?: 0.0

        val rating = round(ratingDouble).toInt()

        if(rating>=1){
            holder.one.setImageResource(R.drawable.ic_star_color)
        }
        if(rating>=2){
            holder.two.setImageResource(R.drawable.ic_star_color)
        }
        if(rating>=3){
            holder.three.setImageResource(R.drawable.ic_star_color)
        }
        if(rating>=4){
            holder.four.setImageResource(R.drawable.ic_star_color)
        }
        if(rating>=5){
            holder.five.setImageResource(R.drawable.ic_star_color)
        }




        // Click listener for the whole item
        holder.itemView.setOnClickListener {
            onItemClick(tutor)
        }
    }

    override fun getItemCount(): Int = tutorList.size

    // Update list
    fun submitList(list: List<TutorForList>) {
        tutorList = list
        notifyDataSetChanged()
    }
}
