package com.example.soloiraplanner.domain.repository

import com.example.soloiraplanner.data.database.IraContributionEntity
import kotlinx.coroutines.flow.Flow

interface IraRepository {
    fun getContributions(): Flow<List<IraContributionEntity>>
    suspend fun addContribution(amount: Double, year: Int)
}
