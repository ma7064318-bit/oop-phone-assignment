package com.example.oopassignment.logic

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Smartphone
import androidx.compose.material.icons.rounded.Dialpad
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Phone(val brand: String, val icon: ImageVector) {
    abstract fun performCoreFunction(): String
    abstract fun getDetails(): String

    class SmartPhone(brand: String) : Phone(brand, Icons.Rounded.Smartphone) {
        override fun performCoreFunction() = "Browsing the Web at 5G speeds!"
        override fun getDetails() = "$brand: A powerful device for apps and internet."
    }

    class BasicPhone(brand: String) : Phone(brand, Icons.Rounded.Dialpad) {
        override fun performCoreFunction() = "Making a standard voice call."
        override fun getDetails() = "$brand: A reliable device for calls and long battery life."
    }
}
