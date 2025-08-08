package com.example.yogacourse.presentation.ui.edit

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.example.yogacourse.R
import com.example.yogacourse.data.firebase.FirebaseSyncService
import com.example.yogacourse.data.local.YogaDatabase
import com.example.yogacourse.presentation.utils.DayOfWeek
import com.example.yogacourse.data.model.YogaEntity
import com.example.yogacourse.data.repository.YogaRepository
import com.example.yogacourse.presentation.viewmodel.YogaCourseViewModel
import com.example.yogacourse.presentation.viewmodel.YogaCourseViewModelFactory
import kotlinx.coroutines.launch

class EditYogaCourseActivity : AppCompatActivity() {

    private lateinit var viewModel: YogaCourseViewModel
    private var courseId: Int = -1

    // UI elements
    private lateinit var daySpinner: Spinner
    private lateinit var typeSpinner: Spinner
    private lateinit var timeEdit: EditText
    private lateinit var capacityEdit: EditText
    private lateinit var durationEdit: EditText
    private lateinit var priceEdit: EditText
    private lateinit var descriptionEdit: EditText
    private lateinit var buttonUpdate: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_yoga_course)

        initViews()

        val dao = YogaDatabase.getInstance(applicationContext).yogaDao()
        val repository = YogaRepository(dao)
        val factory = YogaCourseViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[YogaCourseViewModel::class.java]

        courseId = intent.getIntExtra("COURSE_ID", -1)
        if (courseId == -1) {
            Toast.makeText(this, "No course ID provided", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        setupSpinners()
        loadCourseData()
    }

    private fun initViews() {
        daySpinner = findViewById(R.id.spinnerDay)
        typeSpinner = findViewById(R.id.spinnerType)
        timeEdit = findViewById(R.id.editTextTime)
        capacityEdit = findViewById(R.id.editTextCapacity)
        durationEdit = findViewById(R.id.editTextDuration)
        priceEdit = findViewById(R.id.editTextPrice)
        descriptionEdit = findViewById(R.id.editTextDescription)
        buttonUpdate = findViewById(R.id.buttonUpdateCourse)
    }

    private fun setupSpinners() {
        val dayAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, DayOfWeek.values())
        dayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        daySpinner.adapter = dayAdapter

        val types = listOf("Flow Yoga", "Aerial Yoga", "Family Yoga")
        val typeAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, types)
        typeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        typeSpinner.adapter = typeAdapter
    }

    private fun loadCourseData() {
        lifecycleScope.launch {
            val course = viewModel.getCourseById(courseId)
            if (course != null) {
                prefillForm(course)

                buttonUpdate.setOnClickListener {
                    val updatedCourse = buildUpdatedCourse(course)
                    if (updatedCourse != null) {
                        viewModel.updateCourse(updatedCourse)
                        FirebaseSyncService.updateCourse(updatedCourse)
                        Toast.makeText(this@EditYogaCourseActivity, "Course updated!", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                }
            } else {
                Toast.makeText(this@EditYogaCourseActivity, "Course not found", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }

    private fun prefillForm(course: YogaEntity) {
        val types = listOf("Flow Yoga", "Aerial Yoga", "Family Yoga")
        daySpinner.setSelection(DayOfWeek.values().indexOf(course.dayOfWeek))
        timeEdit.setText(course.time)
        capacityEdit.setText(course.capacity.toString())
        durationEdit.setText(course.duration.toString())
        priceEdit.setText(course.price.toString())
        typeSpinner.setSelection(types.indexOf(course.type))
        descriptionEdit.setText(course.description ?: "")
    }

    private fun buildUpdatedCourse(course: YogaEntity): YogaEntity? {
        val day = daySpinner.selectedItem as DayOfWeek
        val time = timeEdit.text.toString()
        val capacity = capacityEdit.text.toString().toIntOrNull()
        val duration = durationEdit.text.toString().toIntOrNull()
        val price = priceEdit.text.toString().toDoubleOrNull()
        val type = typeSpinner.selectedItem.toString()
        val description = descriptionEdit.text.toString().takeIf { it.isNotBlank() }

        if (time.isBlank() || capacity == null || duration == null || price == null) {
            Toast.makeText(this, "Please fill in all required fields", Toast.LENGTH_SHORT).show()
            return null
        }

        return YogaEntity(
            id = course.id,
            dayOfWeek = day,
            time = time,
            capacity = capacity,
            duration = duration,
            price = price,
            type = type,
            description = description
        )
    }
}