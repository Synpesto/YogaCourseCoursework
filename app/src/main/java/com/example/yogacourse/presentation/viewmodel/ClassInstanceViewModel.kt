package com.example.yogacourse.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.yogacourse.data.firebase.FirebaseSyncService
import com.example.yogacourse.data.model.ClassInstanceEntity
import com.example.yogacourse.data.repository.ClassInstanceRepository
import kotlinx.coroutines.launch

class ClassInstanceViewModel(
    private val repository: ClassInstanceRepository
) : ViewModel() {

    private val _instances = MutableLiveData<List<ClassInstanceEntity>>()
    val instances: LiveData<List<ClassInstanceEntity>> = _instances
    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error
    fun loadInstances(courseId: Int) {
        viewModelScope.launch {
            _instances.value = repository.getInstancesForCourse(courseId)
        }
    }

    fun addInstance(instance: ClassInstanceEntity) {
        viewModelScope.launch {
            try {
                val id = repository.insert(instance) // Get the new Room-generated ID
                val instanceWithId = instance.copy(id = id.toInt()) // Copy with correct ID
                FirebaseSyncService.addInstance(instanceWithId) // Push to Firebase
                loadInstancesForCourse(instance.courseId) // Refresh the list
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

    fun updateInstance(instance: ClassInstanceEntity) {
        viewModelScope.launch {
            repository.update(instance)
            loadInstances(instance.courseId)
        }
    }

    fun deleteInstance(instance: ClassInstanceEntity) {
        viewModelScope.launch {
            repository.delete(instance)
            loadInstances(instance.courseId)
        }
    }

    fun searchByTeacher(name: String) {
        viewModelScope.launch {
            _instances.value = repository.searchByTeacher("%$name%") // prefix matching
        }
    }

    fun searchByDate(date: String) {
        viewModelScope.launch {
            _instances.value = repository.searchByDate(date)
        }
    }

    fun searchByDayOfWeek(day: String) {
        viewModelScope.launch {
            _instances.value = repository.searchByDayOfWeek(day)
        }
    }
    fun loadInstancesForCourse(courseId: Int) {
        viewModelScope.launch {
            try {
                val instances = repository.getInstancesByCourseId(courseId)
                _instances.value = instances
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }
}

