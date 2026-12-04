package com.example.tugas8.domain

data class Koordinat(val lat: Double, val lon: Double)

/** Empat gedung kampus; awalnya tiga, ditambah satu sesuai soal. */
val GEDUNG: Map<String, Koordinat> = mapOf(
    "GKU 1" to Koordinat(-6.9700, 107.6300),
    "GKU 2" to Koordinat(-6.9750, 107.6360),
    "Lab TI" to Koordinat(-6.9680, 107.6280),
    "Perpustakaan" to Koordinat(-6.9800, 107.6400),
)

/**
 * Gedung dengan jarak kuadrat terkecil.
 * Jarak kuadrat cukup untuk memilih yang terdekat; tidak perlu akar.
 */
fun gedungTerdekat(posisi: Koordinat): String? = GEDUNG.minByOrNull { (_, g) ->
    (g.lat - posisi.lat) * (g.lat - posisi.lat) +
        (g.lon - posisi.lon) * (g.lon - posisi.lon)
}?.key
