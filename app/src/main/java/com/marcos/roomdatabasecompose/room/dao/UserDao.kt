package com.marcos.roomdatabasecompose.room.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.marcos.roomdatabasecompose.room.entities.User
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(user: User)

    @Query("select * from user_table")
    fun getAllUsers(): Flow<List<User>>

    @Delete
    suspend fun delete(user: User)

}