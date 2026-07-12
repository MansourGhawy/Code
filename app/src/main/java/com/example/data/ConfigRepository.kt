package com.example.data

import kotlinx.coroutines.flow.Flow

class ConfigRepository(private val configDao: ConfigDao) {
    val configFlow: Flow<SecurityConfig?> = configDao.getConfigFlow()

    suspend fun getConfig(): SecurityConfig? = configDao.getConfig()

    suspend fun saveConfig(config: SecurityConfig) {
        configDao.insertOrUpdateConfig(config)
    }

    suspend fun clearAll() {
        configDao.clearConfig()
    }
}
