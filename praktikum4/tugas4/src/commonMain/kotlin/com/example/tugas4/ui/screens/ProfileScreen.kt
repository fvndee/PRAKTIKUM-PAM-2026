package com.example.tugas4.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.tugas4.model.ProfileUiState

@Composable
fun ProfileScreen(
    state: ProfileUiState,
    onEdit: () -> Unit,
    onSave: (String, String, String) -> Unit,
    onCancel: () -> Unit,
    onDarkModeChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier.fillMaxWidth().padding(16.dp)) {
        Text("Profile App", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(16.dp))

        Row(modifier = Modifier.fillMaxWidth()) {
            Text("Dark mode", modifier = Modifier.weight(1f))
            Switch(checked = state.darkMode, onCheckedChange = onDarkModeChange)
        }
        Spacer(Modifier.height(16.dp))

        if (state.sedangEdit) {
            ProfileEditor(state, onSave, onCancel)
        } else {
            Text("Nama: ${state.nama}")
            Text("Email: ${state.email}")
            Text("Bio: ${state.bio}")
            Spacer(Modifier.height(16.dp))
            Button(onClick = onEdit) { Text("Edit profil") }
        }
    }
}

@Composable
private fun ProfileEditor(
    state: ProfileUiState,
    onSave: (String, String, String) -> Unit,
    onCancel: () -> Unit,
) {
    var nama by remember(state.sedangEdit) { mutableStateOf(state.nama) }
    var email by remember(state.sedangEdit) { mutableStateOf(state.email) }
    var bio by remember(state.sedangEdit) { mutableStateOf(state.bio) }

    TextField(nama, { nama = it }, label = { Text("Nama") }, modifier = Modifier.fillMaxWidth())
    TextField(email, { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
    TextField(bio, { bio = it }, label = { Text("Bio") }, modifier = Modifier.fillMaxWidth())
    Spacer(Modifier.height(12.dp))
    Row {
        Button(onClick = { onSave(nama, email, bio) }) { Text("Simpan") }
        Spacer(Modifier.padding(4.dp))
        OutlinedButton(onClick = onCancel) { Text("Batal") }
    }
}
