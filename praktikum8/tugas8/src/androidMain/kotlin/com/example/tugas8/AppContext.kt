package com.example.tugas8

import android.content.Context

/** Menyimpan applicationContext untuk fitur Android yang butuh Context. */
object AppContext {
    private var value: Context? = null

    fun pasang(context: Context) {
        value = context.applicationContext
    }

    fun get(): Context? = value
}
