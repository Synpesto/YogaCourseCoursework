package com.example.yogacourse.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.yogacourse.data.model.YogaEntity
import com.example.yogacourse.data.repository.IYogaRepository
import kotlinx.coroutines.launch

class YogaCourseViewModel(
    private val repository: IYogaRepository
) : ViewModel() {
    private val _courses = MutableLiveData<List<YogaEntity>>()
    val courses: LiveData<List<YogaEntity>> = _courses

    private val _selectedCourse = MutableLiveData<YogaEntity?>()
    val selectedCourse: LiveData<YogaEntity?> = _selectedCourse

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun loadAllCourses() {
        viewModelScope.launch {
            try {
                val allCourses = repository.getAllCourses()
                _courses.postValue(allCourses)
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

    fun addCourse(course: YogaEntity) {
        viewModelScope.launch {
            try {
                repository.insert(course)
                loadAllCourses()
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }
    suspend fun getCourseById(courseId: Int): YogaEntity? {
        return repository.getCourseById(courseId)
    }
    fun updateCourse(course: YogaEntity) {
        viewModelScope.launch {
            try {
                repository.update(course)
                loadAllCourses()
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

    fun deleteCourse(course: YogaEntity) {
        viewModelScope.launch {
            try {
                repository.delete(course)
                loadAllCourses()
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

    fun selectCourse(course: YogaEntity?) {
        _selectedCourse.value = course
    }
}