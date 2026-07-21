package com.example.oopassignment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import com.example.oopassignment.ui.theme.OOPASSIGNMENTTheme

import com.example.oopassignment.ui.AdaptiveApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OOPASSIGNMENTTheme {
                AdaptiveApp()
            }
        }
    }
}

