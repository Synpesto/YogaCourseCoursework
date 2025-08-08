package com.example.yogacourse.presentation.ui.add

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.yogacourse.R
import com.example.yogacourse.data.local.YogaDatabase
import com.example.yogacourse.presentation.utils.DayOfWeek
import com.example.yogacourse.data.model.YogaEntity
import com.example.yogacourse.data.repository.YogaRepository
import com.example.yogacourse.presentation.viewmodel.YogaCourseViewModel
import com.example.yogacourse.presentation.viewmodel.YogaCourseViewModelFactory

class AddYogaCourseActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_yoga_course)

        val daySpinner = findViewById<Spinner>(R.id.spinnerDay)
        val typeSpinner = findViewById<Spinner>(R.id.spinnerType)

        // Enum
        val dayAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            DayOfWeek.values()
        )
        dayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        daySpinner.adapter = dayAdapter

        // Class Type
        val types = listOf("Flow Yoga", "Aerial Yoga", "Family Yoga")
        val typeAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            types
        )
        typeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        typeSpinner.adapter = typeAdapter

        val dao = YogaDatabase.getInstance(applicationContext).yogaDao()
        val repository = YogaRepository(dao)
        val factory = YogaCourseViewModelFactory(repository)
        val viewModel = ViewModelProvider(this, factory)[YogaCourseViewModel::class.java]

        val btnAdd = findViewById<Button>(R.id.buttonAddCourse)

        btnAdd.setOnClickListener {
            val day = daySpinner.selectedItem as DayOfWeek
            val type = typeSpinner.selectedItem.toString()
            val time = findViewById<EditText>(R.id.editTextTime).text.toString()
            val capacityText = findViewById<EditText>(R.id.editTextCapacity).text.toString()
            val durationText = findViewById<EditText>(R.id.editTextDuration).text.toString()
            val priceText = findViewById<EditText>(R.id.editTextPrice).text.toString()
            val descriptionText = findViewById<EditText>(R.id.editTextDescription)?.text.toString()

            // Validation
            if (time.isBlank() || capacityText.isBlank() || durationText.isBlank() || priceText.isBlank()) {
                Toast.makeText(this, "Please fill in all required fields", Toast.LENGTH_SHORT)
                    .show()
                return@setOnClickListener
            }

            val course = YogaEntity(
                dayOfWeek = day,
                time = time,
                capacity = capacityText.toInt(),
                duration = durationText.toInt(),
                price = priceText.toDouble(),
                type = type,
                description = if (descriptionText.isBlank()) null else descriptionText
            )

            viewModel.addCourse(course)

            Toast.makeText(this, "Course added!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}