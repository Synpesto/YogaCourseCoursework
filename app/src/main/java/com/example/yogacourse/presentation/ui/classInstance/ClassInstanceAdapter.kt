package com.example.yogacourse.presentation.ui.classInstance

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.yogacourse.R
import com.example.yogacourse.data.model.ClassInstanceEntity

class ClassInstanceAdapter(
    private val onItemClick: (ClassInstanceEntity) -> Unit = {}
) : RecyclerView.Adapter<ClassInstanceAdapter.InstanceViewHolder>() {

    private var instances: List<ClassInstanceEntity> = emptyList()

    fun submitList(newInstances: List<ClassInstanceEntity>) {
        instances = newInstances
        notifyDataSetChanged()
    }

    inner class InstanceViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textViewDate: TextView = itemView.findViewById(R.id.textViewInstanceDate)
        val textViewTeacher: TextView = itemView.findViewById(R.id.textViewInstanceTeacher)
        val textViewComment: TextView = itemView.findViewById(R.id.textViewInstanceComment)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): InstanceViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_class_instance, parent, false)
        return InstanceViewHolder(view)
    }

    override fun onBindViewHolder(holder: InstanceViewHolder, position: Int) {
        val instance = instances[position]
        holder.textViewDate.text = "Date: ${instance.date}"
        holder.textViewTeacher.text = "Teacher: ${instance.teacherName}"
        holder.textViewComment.text = instance.comments?.let { "Comment: $it" } ?: ""

        // Add click listener - simple!
        holder.itemView.setOnClickListener {
            onItemClick(instance)
        }
    }

    override fun getItemCount(): Int = instances.size
}
