package com.example.tugas3.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp

@Composable
fun SapaPelapor(nama: String, modifier: Modifier = Modifier) {
    Text(
        text = "Halo, $nama",
        modifier = modifier,
        fontSize = 24.sp,
    )
}
