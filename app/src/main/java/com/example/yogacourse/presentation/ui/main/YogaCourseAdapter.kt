package com.example.yogacourse.presentation.ui.main

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.yogacourse.data.model.YogaEntity
import com.example.yogacourse.databinding.ItemYogaCourseBinding

class YogaCourseAdapter(
    private var courses: List<YogaEntity>,
    private var onEditClick: (YogaEntity) -> Unit,
    private var onAssignClick: (YogaEntity) -> Unit,
    private var onDeleteClick: (YogaEntity) -> Unit,
) : RecyclerView.Adapter<YogaCourseAdapter.CourseViewHolder>()  {
    inner class CourseViewHolder(private val binding: ItemYogaCourseBinding) :
            RecyclerView.ViewHolder(binding.root){
            fun bind(course: YogaEntity){
                binding.textViewDay.text = course.dayOfWeek.name
                binding.textViewTime.text = "Time: ${course.time}"
                binding.textViewType.text = course.type
                binding.textViewCapacity.text = "Capacity: ${course.capacity} pax"
                binding.textViewDuration.text = "Duration: ${course.duration} minute(s)"
                binding.textViewPrice.text = "Price: ${course.price} £"
                binding.textViewDescription.text = course.description ?: ""

                // Edit button
                binding.buttonEditCourse.setOnClickListener {
                    onEditClick(course)
                }

                // Assign Teacher button
                binding.buttonAssignTeacher.setOnClickListener {
                    onAssignClick(course)
                }

                // Delete button
                binding.buttonDeleteCourse.setOnClickListener {
                    onDeleteClick(course)
                }
            }


        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CourseViewHolder {
        val binding = ItemYogaCourseBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CourseViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return courses.size
    }

    override fun onBindViewHolder(holder: CourseViewHolder, position: Int) {
        holder.bind(courses[position])
    }
    fun updateData(newCourses: List<YogaEntity>) {
        courses = newCourses
        notifyDataSetChanged()
    }

}