package com.example.findtutor.Adapter


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.findtutor.Model.TutorEducation
import com.example.findtutor.R

class TutorEducationAdapter(
    private var list: List<TutorEducation>,
    private val onDeleteClick: ((TutorEducation) -> Unit)? = null // delete icon click
) : RecyclerView.Adapter<TutorEducationAdapter.EduViewHolder>() {

    class EduViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val school: TextView = itemView.findViewById(R.id.school)
        val subjects: TextView = itemView.findViewById(R.id.subjects)
        val year: TextView = itemView.findViewById(R.id.year)
        val deleteIcon: View = itemView.findViewById(R.id.delete) // note: change id if needed
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EduViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_education, parent, false)
        return EduViewHolder(view)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: EduViewHolder, position: Int) {
        val item = list[position]
        holder.school.text = item.school ?: ""
        holder.subjects.text = item.subjects ?: ""
        holder.year.text = item.year?.toString() ?: ""

        holder.deleteIcon.setOnClickListener {
            onDeleteClick?.invoke(item)
        }
    }

    fun updateList(newList: List<TutorEducation>) {
        list = newList
        notifyDataSetChanged()
    }
}
