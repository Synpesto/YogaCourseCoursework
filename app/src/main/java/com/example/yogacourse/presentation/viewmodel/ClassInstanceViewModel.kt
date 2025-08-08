package com.example.yogacourse.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.yogacourse.data.model.ClassInstanceEntity
import com.example.yogacourse.data.repository.ClassInstanceRepository
import kotlinx.coroutines.launch

class ClassInstanceViewModel(
    private val repository: ClassInstanceRepository
) : ViewModel() {

    private val _instances = MutableLiveData<List<ClassInstanceEntity>>()
    val instances: LiveData<List<ClassInstanceEntity>> = _instances

    fun loadInstances(courseId: Int) {
        viewModelScope.launch {
            _instances.value = repository.getInstancesForCourse(courseId)
        }
    }

    fun addInstance(instance: ClassInstanceEntity) {
        viewModelScope.launch {
            repository.insert(instance)
            loadInstances(instance.courseId)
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
}

