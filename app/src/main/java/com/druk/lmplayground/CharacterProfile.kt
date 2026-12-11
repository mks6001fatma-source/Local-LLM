
package com.druk.lmplayground.conversation

/**
 * Stores the information and instructions for one roleplay character.
 */
data class CharacterProfile(
    val id: String,
    val name: String,
    val description: String = "",
    val personality: String = "",
    val scenario: String = "",
    val systemPrompt: String = "",
    val imageUri: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)
