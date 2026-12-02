package com.example.tugas4.ui.bagian1

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/** Q4: tiga cara menulis state yang maknanya persis sama. */
@Composable
fun TigaGayaState() {
    var gaya1 by remember { mutableStateOf("") }
    val gaya2 = remember { mutableStateOf("") }
    val (gaya3, setGaya3) = remember { mutableStateOf("") }

    OutlinedTextField(
        value = gaya1,
        onValueChange = { gaya1 = it },
        label = { Text("var ... by remember { mutableStateOf }") },
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
    )
    OutlinedTextField(
        value = gaya2.value,
        onValueChange = { gaya2.value = it },
        label = { Text("val ... = remember { mutableStateOf }") },
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
    )
    OutlinedTextField(
        value = gaya3,
        onValueChange = setGaya3,
        label = { Text("val (x, setX) = remember { mutableStateOf }") },
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
    )

    Text("panjang: ${gaya1.length} / ${gaya2.value.length} / ${gaya3.length}")
}
