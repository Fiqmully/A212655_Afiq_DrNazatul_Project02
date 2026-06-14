package com.example.a212655_afiq_drnazatul_lab01

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.a212655_afiq_drnazatul_lab01.Data.AppDatabase
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ProfileViewModel(application: Application) : AndroidViewModel(application) {
    private val userDao = AppDatabase.getDatabase(application).userDao()

    val userProfile: StateFlow<UserProfile> = userDao.getUserProfile()
        .map { it ?: UserProfile() }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = UserProfile()
        )

    fun updateProfile(newName: String, newEmail: String) {
        viewModelScope.launch {
            userDao.insertOrUpdate(UserProfile(name = newName, email = newEmail))
        }
    }
}
