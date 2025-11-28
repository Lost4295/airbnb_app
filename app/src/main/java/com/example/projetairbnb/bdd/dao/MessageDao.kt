package com.example.projetairbnb.bdd.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.projetairbnb.bdd.entity.MessageEntity

@Dao
interface MessageDao {

    @Query("SELECT * FROM messages")
    suspend fun getAll(): List<MessageEntity>

    @Query("SELECT * FROM messages WHERE id = :id")
    suspend fun getById(id: Int): MessageEntity?

    @Insert
    suspend fun insert(vararg apartments: MessageEntity)
    
    @Update
    suspend fun update(apartment: MessageEntity)
    @Delete
    suspend fun delete(apartment: MessageEntity)
}
