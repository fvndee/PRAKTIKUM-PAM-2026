package com.example.tugas4.model

data class ProfileUiState(
    val nama: String = "Rina Wijaya",
    val email: String = "rina@example.com",
    val bio: String = "Mahasiswa Teknik Informatika",
    val sedangEdit: Boolean = false,
    val darkMode: Boolean = false,
)
