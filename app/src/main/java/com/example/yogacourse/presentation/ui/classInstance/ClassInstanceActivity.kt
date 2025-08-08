package com.example.yogacourse.presentation.ui.instance

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.yogacourse.R
import com.example.yogacourse.data.local.YogaDatabase
import com.example.yogacourse.data.model.ClassInstanceEntity
import com.example.yogacourse.presentation.utils.DayOfWeek
import com.example.yogacourse.data.repository.ClassInstanceRepository
import com.example.yogacourse.presentation.ui.classInstance.ClassInstanceAdapter
import com.example.yogacourse.presentation.viewmodel.ClassInstanceViewModel
import com.example.yogacourse.presentation.viewmodel.ClassInstanceViewModelFactory
import java.text.SimpleDateFormat
import java.util.*

class ClassInstanceActivity : AppCompatActivity() {

    private lateinit var viewModel: ClassInstanceViewModel
    private var courseId: Int = -1
    private lateinit var courseDay: DayOfWeek

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_class_instance)

        // Get the course ID and day of week passed from intent
        courseId = intent.getIntExtra("COURSE_ID", -1)
        val courseDayString = intent.getStringExtra("COURSE_DAY")
        courseDay = DayOfWeek.valueOf(courseDayString ?: "MONDAY")

        val editTextDate = findViewById<EditText>(R.id.editTextDate)
        val editTextTeacher = findViewById<EditText>(R.id.editTextTeacher)
        val editTextComment = findViewById<EditText>(R.id.editTextComment)
        val buttonAdd = findViewById<Button>(R.id.buttonAddInstance)
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewInstances)

        // Initialize ViewModel
        val dao = YogaDatabase.getInstance(applicationContext).classInstanceDao()
        val repository = ClassInstanceRepository(dao)
        val factory = ClassInstanceViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[ClassInstanceViewModel::class.java]

        recyclerView.layoutManager = LinearLayoutManager(this)
        val adapter = ClassInstanceAdapter()
        recyclerView.adapter = adapter

        // Observe LiveData
        viewModel.instances.observe(this) { instances ->
            adapter.submitList(instances)
        }

        // Load instances for this course
        viewModel.loadInstances(courseId)


        // Set up DatePicker
        editTextDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            val datePicker = DatePickerDialog(
                this,
                { _, year, month, dayOfMonth ->
                    val selectedDate = Calendar.getInstance()
                    selectedDate.set(year, month, dayOfMonth)
                    val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                    editTextDate.setText(sdf.format(selectedDate.time))
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            )
            datePicker.show()
        }

        // Handle add button
        buttonAdd.setOnClickListener {
            val dateStr = editTextDate.text.toString()
            val teacher = editTextTeacher.text.toString()
            val comment = editTextComment.text.toString()

            // Validate required fields
            if (dateStr.isBlank() || teacher.isBlank()) {
                Toast.makeText(this, "Date and Teacher are required.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Check if date matches course day
            val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            val date = sdf.parse(dateStr)
            val dayOfWeek = SimpleDateFormat("EEEE", Locale.getDefault()).format(date).uppercase()
            if (dayOfWeek != courseDay.name) {
                Toast.makeText(
                    this,
                    "Selected date does not match course day (${courseDay.name}).",
                    Toast.LENGTH_LONG
                ).show()
                return@setOnClickListener
            }

            // Save to DB
            val instance = ClassInstanceEntity(
                courseId = courseId,
                date = dateStr,
                teacherName = teacher,
                comments = comment.takeIf { it.isNotBlank() }
            )
            viewModel.addInstance(instance)

            // Clear the form
            editTextDate.text.clear()
            editTextTeacher.text.clear()
            editTextComment.text.clear()

            Toast.makeText(this, "Class instance added", Toast.LENGTH_SHORT).show()
        }
    }
    override fun onResume() {
        super.onResume()
        courseId.let { viewModel.loadInstances(it) }
    }
}
