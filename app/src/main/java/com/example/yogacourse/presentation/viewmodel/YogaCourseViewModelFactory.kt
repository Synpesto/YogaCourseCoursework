package com.example.yogacourse.presentation.viewmodel;

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.yogacourse.data.repository.IYogaRepository

class YogaCourseViewModelFactory (
        private val repository: IYogaRepository
) : ViewModelProvider.Factory {
        override fun <T: ViewModel> create(modelClass: Class<T>): T {
                if (modelClass.isAssignableFrom(YogaCourseViewModel::class.java)) {
                        return YogaCourseViewModel(repository) as T
                }
                throw IllegalArgumentException("Unknown ViewModel class")
        }
}

