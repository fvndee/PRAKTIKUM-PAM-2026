package org.example.praktikum1

/** Nama platform, diisi berbeda di tiap target lewat expect/actual. */
expect fun platformName(): String

const val MAHASISWA = "Rajendra Rifandhy"
const val NIM = "124140099"

fun greeting(): String = "Halo, $MAHASISWA!"
