package com.example.projetairbnb.bdd.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.projetairbnb.bdd.entity.ConversationEntity

@Dao
interface ConversationDao {

    @Query("SELECT * FROM conversations")
    suspend fun getAll(): List<ConversationEntity>

    @Query("SELECT * FROM conversations WHERE id = :id")
    suspend fun getById(id: Int): ConversationEntity?

    @Insert
    suspend fun insert(vararg apartments: ConversationEntity)
    
    @Update
    suspend fun update(apartment: ConversationEntity)
    @Delete
    suspend fun delete(apartment: ConversationEntity)
}
