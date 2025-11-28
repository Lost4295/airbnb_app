package com.example.projetairbnb.bdd.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.projetairbnb.bdd.entity.UserEntity

@Dao
interface UserDao {

    @Query("SELECT * FROM users")
    suspend fun getAll(): List<UserEntity>

    @Query("SELECT * FROM users WHERE id = :id")
    suspend fun getById(id: Int): UserEntity?

    @Insert
    suspend fun insert(vararg apartments: UserEntity)
    
    @Update
    suspend fun update(apartment: UserEntity)
    @Delete
    suspend fun delete(apartment: UserEntity)
}
