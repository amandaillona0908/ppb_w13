package com.example.studentapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.studentapp.data.Siswa
import com.example.studentapp.util.isValidEmail

@Composable
fun EditDialog(
    siswa: Siswa,
    onDismiss: () -> Unit,
    onSave: (Siswa) -> Unit
) {
    var nama by remember { mutableStateOf(siswa.nama) }
    var email by remember { mutableStateOf(siswa.email) }

    val emailError = email.isNotEmpty() && !isValidEmail(email)
    val canSave = nama.isNotBlank() && isValidEmail(email)

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit Siswa") },
        text = {
            Column {
                OutlinedTextField(
                    value = nama,
                    onValueChange = { nama = it },
                    label = { Text("Nama") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    isError = emailError,
                    supportingText = if (emailError) {
                        { Text("Format email tidak valid") }
                    } else null
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onSave(siswa.copy(nama = nama, email = email)) },
                enabled = canSave
            ) {
                Text("Simpan")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Batal") }
        }
    )
}