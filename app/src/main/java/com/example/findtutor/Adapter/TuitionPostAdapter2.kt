package com.example.findtutor.Adapter


import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.findtutor.Activity.PostDetailsActivity
import com.example.findtutor.Activity.UpdateTutionPostActivity
import com.example.findtutor.Class.DateTimeHelper
import com.example.findtutor.Model.TuitionPost
import com.example.findtutor.R

class TuitionPostAdapter2(
    private val context : Context,
    private val tuitionList: List<TuitionPost>
) : RecyclerView.Adapter<TuitionPostAdapter2.TuitionViewHolder>() {

    inner class TuitionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.title)
        val tvSubtitle: TextView = itemView.findViewById(R.id.description)
        val tvPrice: TextView = itemView.findViewById(R.id.salary)
        val tvLocation: TextView = itemView.findViewById(R.id.location)
        val tvTime: TextView = itemView.findViewById(R.id.date)


        fun bind(post: TuitionPost) {
            tvTitle.text = post.getTitle()
            tvSubtitle.text = post.getDescription()
            tvPrice.text = "TK ${post.getBudget()?.toInt() ?: 0}"

            val location = listOfNotNull(
                post.getArea(),
                post.getThana(),
                post.getDistrict()
            ).joinToString(", ")
            tvLocation.text = location.ifEmpty { "Location not set" }


            tvTime.text = DateTimeHelper.formatPostDateTime(post.getCreatedAt())

            itemView.setOnClickListener {
                val intent = Intent(context, UpdateTutionPostActivity::class.java)
                intent.putExtra("post_id",post.getPostId())
                context.startActivity(intent)

            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TuitionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tution_post, parent, false)
        return TuitionViewHolder(view)
    }

    override fun onBindViewHolder(holder: TuitionViewHolder, position: Int) {
        val post = tuitionList[position]
        holder.bind(post)
    }

    override fun getItemCount(): Int = tuitionList.size
}
