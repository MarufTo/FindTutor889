package com.example.findtutor.Adapter


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.findtutor.Model.TutorExperience
import com.example.findtutor.R

class TutorExperienceAdapter(
    private var list: List<TutorExperience>,
    private val onDeleteClick: ((TutorExperience) -> Unit)? = null
) : RecyclerView.Adapter<TutorExperienceAdapter.ExpViewHolder>() {

    class ExpViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.title)
        val description: TextView = itemView.findViewById(R.id.description)
        val year: TextView = itemView.findViewById(R.id.year)
        val deleteIcon: ImageView = itemView.findViewById(R.id.delete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExpViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_experience, parent, false)
        return ExpViewHolder(view)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: ExpViewHolder, position: Int) {
        val item = list[position]
        holder.title.text = item.title ?: ""
        holder.description.text = item.description ?: ""
        holder.year.text = item.year?.toString() ?: ""

        holder.deleteIcon.setOnClickListener {
            onDeleteClick?.invoke(item)
        }
    }

    fun updateList(newList: List<TutorExperience>) {
        list = newList
        notifyDataSetChanged()
    }
}
