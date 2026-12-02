package com.example.tugas3

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val kotak = listOf("Baru", "Diproses", "Selesai")

/** Tiga pilihan verticalArrangement berdampingan, dimuat di satu layar. */
@Composable
fun HalamanAlignment() {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                IsiAlignment()
            }
        }
    }
}

@Composable
fun IsiAlignment() {
    Pilihan("spacedBy(12.dp)", Arrangement.spacedBy(12.dp))
    Spacer(Modifier.height(10.dp))
    Pilihan("SpaceBetween", Arrangement.SpaceBetween)
    Spacer(Modifier.height(10.dp))
    Pilihan("Center", Arrangement.Center)
}

@Composable
private fun Pilihan(nama: String, susunan: Arrangement.Vertical) {
    Text(nama, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
            .background(Color(0xFFF2F0E6)),
        verticalArrangement = susunan,
    ) {
        kotak.forEach { s ->
            Text(
                text = s,
                modifier = Modifier
                    .background(Color(0xFFE8D9A8), MaterialTheme.shapes.small)
                    .padding(horizontal = 8.dp, vertical = 2.dp),
                fontSize = 12.sp,
            )
        }
    }
}
