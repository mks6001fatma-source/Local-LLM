
package com.druk.lmplayground.conversation

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "characters")
data class CharacterProfile(
    @PrimaryKey
    val id: String,
    val name: String,
    val description: String = "",
    val personality: String = "",
    val scenario: String = "",
    val systemPrompt: String = "",
    val imageUri: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)

