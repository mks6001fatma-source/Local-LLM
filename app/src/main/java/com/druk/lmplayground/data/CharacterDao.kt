
package com.druk.lmplayground.data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.druk.lmplayground.conversation.CharacterProfile

@Dao
interface CharacterDao {

    @Query("SELECT * FROM characters ORDER BY createdAt DESC")
    fun getAll(): LiveData<List<CharacterProfile>>

    @Query("SELECT * FROM characters WHERE id = :id")
    suspend fun getById(id: String): CharacterProfile?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(character: CharacterProfile)

    @Update
    suspend fun update(character: CharacterProfile)

    @Query("DELETE FROM characters WHERE id = :id")
    suspend fun delete(id: String)
}
