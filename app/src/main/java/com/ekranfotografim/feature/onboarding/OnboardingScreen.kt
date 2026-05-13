package com.ekranfotografim.feature.onboarding

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun OnboardingScreen(onContinue: () -> Unit) { Button(onClick = onContinue) { Text("Devam") } }
