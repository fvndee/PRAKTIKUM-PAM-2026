package com.example.tugas7.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Komponen tanpa state: tidak menyimpan nilai apa pun sendiri.
 * `value` turun dari parent, `onValueChange` naik kembali ke parent.
 * onValueChange ditaruh terakhir supaya pemanggil bisa memakai trailing lambda.
 */
@Composable
fun KolomTeks(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    onValueChange: (String) -> Unit,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
    )
}


