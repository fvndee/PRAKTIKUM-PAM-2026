package com.example.tugas7.nav

import kotlinx.serialization.Serializable

/**
 * Rute bertipe: tiap tujuan adalah kelas, bukan string.
 * Argumen ikut jadi properti kelas, jadi salah tipe ketahuan saat kompilasi.
 */
@Serializable
object RuteBeranda

@Serializable
object RuteAsisten

@Serializable
object RuteProfil

@Serializable
data class RuteDetail(val id: Int)

@Serializable
object RuteForm


