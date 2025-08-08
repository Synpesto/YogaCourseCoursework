package com.example.yogacourse.presentation.ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.yogacourse.R
import com.example.yogacourse.data.local.YogaDatabase
import com.example.yogacourse.data.model.ClassInstanceEntity
import com.example.yogacourse.data.repository.ClassInstanceRepository
import com.example.yogacourse.presentation.ui.classInstance.ClassInstanceAdapter
import com.example.yogacourse.presentation.viewmodel.ClassInstanceViewModel
import com.example.yogacourse.presentation.viewmodel.ClassInstanceViewModelFactory

class SearchActivity : ComponentActivity() {

    private lateinit var viewModel: ClassInstanceViewModel
    private lateinit var adapter: ClassInstanceAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)

        val editTextSearch = findViewById<EditText>(R.id.editTextSearch)
        val buttonSearch = findViewById<Button>(R.id.buttonSearch)
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewSearchResults)

        // Create adapter with click handling - simple!
        adapter = ClassInstanceAdapter { classInstance ->
            // When user clicks on a search result, show a simple dialog with details
            showClassDetails(classInstance)
        }
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // Initialize ViewModel properly
        val dao = YogaDatabase.getInstance(applicationContext).classInstanceDao()
        val repository = ClassInstanceRepository(dao)
        val factory = ClassInstanceViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[ClassInstanceViewModel::class.java]

        viewModel.instances.observe(this) { list ->
            adapter.submitList(list)
        }

        buttonSearch.setOnClickListener {
            val query = editTextSearch.text.toString().trim()

            when {
                query.matches(Regex("\\d{4}-\\d{2}-\\d{2}")) -> {
                    viewModel.searchByDate(query)
                }
                query.equals("monday", true) ||
                        query.equals("tuesday", true) ||
                        query.equals("wednesday", true) ||
                        query.equals("thursday", true) ||
                        query.equals("friday", true) ||
                        query.equals("saturday", true) ||
                        query.equals("sunday", true) -> {
                    viewModel.searchByDayOfWeek(query)
                }
                else -> {
                    viewModel.searchByTeacher(query)
                }
            }
        }
    }

    private fun showClassDetails(classInstance: ClassInstanceEntity) {
        val details = """
            Date: ${classInstance.date}
            Teacher: ${classInstance.teacherName}
            Course ID: ${classInstance.courseId}
            Comments: ${classInstance.comments ?: "No comments"}
        """.trimIndent()

        Toast.makeText(this, details, Toast.LENGTH_LONG).show()
    }
}
