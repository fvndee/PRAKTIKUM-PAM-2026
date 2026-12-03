package com.example.tugas4.viewmodel

import androidx.lifecycle.ViewModel
import com.example.tugas4.model.ProfileUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ProfileViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    fun mulaiEdit() = _uiState.update { it.copy(sedangEdit = true) }
    fun batalEdit() = _uiState.update { it.copy(sedangEdit = false) }
    fun simpanEdit(nama: String, email: String, bio: String) {
        _uiState.update {
            it.copy(
                nama = nama.trim(),
                email = email.trim(),
                bio = bio.trim(),
                sedangEdit = false,
            )
        }
    }

    fun ubahDarkMode(aktif: Boolean) = _uiState.update { it.copy(darkMode = aktif) }
}
