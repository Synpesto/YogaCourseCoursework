package com.example.yogacourse.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.yogacourse.data.repository.ClassInstanceRepository

class ClassInstanceViewModelFactory(
    private val repository: ClassInstanceRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ClassInstanceViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ClassInstanceViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
