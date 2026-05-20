package com.example.findtutor.Adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.findtutor.Model.Review
import com.example.findtutor.R
import java.text.SimpleDateFormat
import java.util.*

class ReviewAdapter(private val reviews: List<Review>) :
    RecyclerView.Adapter<ReviewAdapter.ReviewViewHolder>() {

    inner class ReviewViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val stars: List<ImageView> = listOf(
            itemView.findViewById(R.id.one),
            itemView.findViewById(R.id.two),
            itemView.findViewById(R.id.three),
            itemView.findViewById(R.id.four),
            itemView.findViewById(R.id.five)
        )
        val name: TextView = itemView.findViewById(R.id.name)
        val date: TextView = itemView.findViewById(R.id.date)
        val comment: TextView = itemView.findViewById(R.id.comment)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReviewViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_review, parent, false)
        return ReviewViewHolder(view)
    }

    override fun getItemCount(): Int = reviews.size

    override fun onBindViewHolder(holder: ReviewViewHolder, position: Int) {
        val review = reviews[position]

        // Set reviewer name
        holder.name.text = review.getStudentName() ?: "Anonymous"

        // Set comment
        holder.comment.text = review.getComment() ?: "No review yet"
        if(review.getComment() ==""){
            holder.comment.text = "No review yet"
        }

        // Set formatted date
        review.getCreatedAt()?.let {
            val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            holder.date.text = sdf.format(Date(it))
        } ?: run {
            holder.date.text = ""
        }

        // Set stars
        val rating = review.getRating() ?: 0
        for (i in holder.stars.indices) {
            if (i < rating) {
                holder.stars[i].setImageResource(R.drawable.ic_star_color) // filled star
            } else {
                holder.stars[i].setImageResource(R.drawable.ic_star_gray) // empty star
            }
        }
    }
}
