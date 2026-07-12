package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ConfigDao {
    @Query("SELECT * FROM security_config WHERE id = 0 LIMIT 1")
    fun getConfigFlow(): Flow<SecurityConfig?>

    @Query("SELECT * FROM security_config WHERE id = 0 LIMIT 1")
    suspend fun getConfig(): SecurityConfig?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdateConfig(config: SecurityConfig)

    @Query("DELETE FROM security_config")
    suspend fun clearConfig()
}
