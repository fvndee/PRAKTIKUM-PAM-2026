package com.example.tugas7.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tugas7.data.SumberLaporanOffline
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class QueryDemoViewModel(private val sumber: SumberLaporanOffline) : ViewModel() {
    private val _hasil = MutableStateFlow<List<String>>(emptyList())
    val hasil: StateFlow<List<String>> = _hasil.asStateFlow()

    init { jalankan() }

    fun jalankan() {
        viewModelScope.launch {
            _hasil.value = sumber.ujiSimpanDanBaca()
        }
    }
}
