package com.example.oopassignment.navigation

import kotlinx.serialization.Serializable

import androidx.navigation3.runtime.NavKey

sealed interface AppNavKey : NavKey

@Serializable
data object Home : AppNavKey

@Serializable
data class PrincipleDetail(val principleId: String) : AppNavKey
