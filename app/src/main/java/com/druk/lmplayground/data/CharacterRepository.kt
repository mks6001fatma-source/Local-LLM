
package com.druk.lmplayground.data

import androidx.lifecycle.LiveData
import com.druk.lmplayground.conversation.CharacterProfile

class CharacterRepository(private val dao: CharacterDao) {

    fun getAll(): LiveData<List<CharacterProfile>> =
        dao.getAll()

    suspend fun getById(id: String): CharacterProfile? =
        dao.getById(id)

    suspend fun insert(character: CharacterProfile) =
        dao.insert(character)

    suspend fun update(character: CharacterProfile) =
        dao.update(character)

    suspend fun delete(id: String) =
        dao.delete(id)
}
