package com.example.tugas9.ai

import kotlinx.serialization.Serializable

/**
 * Skema Gemini ditulis sekali di Kotlin, lalu dipakai sebagai body request.
 */
@Serializable
data class Skema(
    val type: String,
    val properties: Map<String, Skema>? = null,
    val items: Skema? = null,
    val enum: List<String>? = null,
    val required: List<String>? = null,
)

private fun teks(enum: List<String>? = null) = Skema(type = "STRING", enum = enum)

val SKEMA_SARAN = Skema(
    type = "OBJECT",
    properties = mapOf(
        "kategori" to teks(KATEGORI),
        "gedung" to teks(GEDUNG),
        "urgensi" to teks(URGENSI),
        "alasan" to teks(),
    ),
    required = listOf("kategori", "gedung", "urgensi"),
)
