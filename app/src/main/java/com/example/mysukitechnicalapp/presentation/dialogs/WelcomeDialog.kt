package com.example.mysukitechnicalapp.presentation.dialogs

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * Created by John Ralph Dela Rosa on 9/28/2025.
 */
@Composable
fun WelcomeDialog(onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Thanks!", color = Color.Yellow)
            }
        },
        title = { Text("Email Confirmed!", fontWeight = FontWeight.Bold, fontSize = 20.sp) },
        text = { Text("Welcome to MySuki! Your email has been confirmed!") },
        containerColor = Color.LightGray,
        titleContentColor = Color(0xFF2F4F4F),
        textContentColor = Color(0xFF2F4F4F)
    )
}