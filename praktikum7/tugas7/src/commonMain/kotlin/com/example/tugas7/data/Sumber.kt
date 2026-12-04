package com.example.tugas7.data

import com.example.tugas7.model.Laporan
import kotlinx.coroutines.flow.Flow

interface Sumber<T> {
    suspend fun semua(): List<T>
    suspend fun ambil(id: Int): T
    fun pantau(id: Int): Flow<T>
    suspend fun kirim(data: T): T
}

