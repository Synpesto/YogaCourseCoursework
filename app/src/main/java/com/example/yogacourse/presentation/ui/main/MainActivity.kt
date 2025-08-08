package com.example.yogacourse.presentation.ui.main

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.yogacourse.data.local.YogaDatabase
import com.example.yogacourse.data.model.YogaEntity
import com.example.yogacourse.data.repository.YogaRepository
import com.example.yogacourse.databinding.ActivityMainBinding
import com.example.yogacourse.presentation.ui.add.AddYogaCourseActivity
import com.example.yogacourse.presentation.ui.edit.EditYogaCourseActivity
import com.example.yogacourse.presentation.ui.SearchActivity
import com.example.yogacourse.presentation.ui.instance.ClassInstanceActivity
import com.example.yogacourse.presentation.viewmodel.YogaCourseViewModel
import com.example.yogacourse.presentation.viewmodel.YogaCourseViewModelFactory

class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: YogaCourseViewModel
    private lateinit var adapter: YogaCourseAdapter
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set up ViewModel
        val dao = YogaDatabase.getInstance(applicationContext).yogaDao()
        val repository = YogaRepository(dao)
        val factory = YogaCourseViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[YogaCourseViewModel::class.java]

        // Set up RecyclerView
        adapter = YogaCourseAdapter(
            courses = listOf(),
            onEditClick = { course -> editCourse(course) },
            onAssignClick = { course -> assignTeacher(course) },
            onDeleteClick = { course -> confirmDeleteCourse(course) },
        )

        binding.recyclerViewCourses.adapter = adapter
        binding.recyclerViewCourses.layoutManager = LinearLayoutManager(this)

        // Observe LiveData
        viewModel.courses.observe(this) { courses ->
            adapter.updateData(courses)
        }

        // Load initial courses
        viewModel.loadAllCourses()

        // Add course button
        binding.buttonAddCourse.setOnClickListener {
            startActivity(Intent(this, AddYogaCourseActivity::class.java))
        }

        // Search course button
        binding.buttonSearch.setOnClickListener {
            startActivity(Intent(this, SearchActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.loadAllCourses()
    }

    private fun editCourse(course: YogaEntity) {
        val intent = Intent(this, EditYogaCourseActivity::class.java).apply {
            putExtra("COURSE_ID", course.id)
        }
        startActivity(intent)
    }

    private fun assignTeacher(course: YogaEntity) {
        val intent = Intent(this, ClassInstanceActivity::class.java).apply {
            putExtra("COURSE_ID", course.id)
            putExtra("COURSE_DAY", course.dayOfWeek.name)
            putExtra("COURSE_TYPE", course.type ?: "Yoga Course")
        }
        startActivity(intent)
    }

    private fun confirmDeleteCourse(course: YogaEntity) {
        AlertDialog.Builder(this)
            .setTitle("Delete Course")
            .setMessage("Are you sure you want to delete this course?")
            .setPositiveButton("Yes") { _, _ ->
                viewModel.deleteCourse(course)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
