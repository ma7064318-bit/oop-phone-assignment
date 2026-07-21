package com.example.oopassignment.data

import kotlinx.serialization.Serializable

@Serializable
data class OOPPrinciple(
    val id: String,
    val name: String,
    val shortDescription: String,
    val detailedExplanation: String,
    val analogy: String,
    val codeSnippet: String
)
