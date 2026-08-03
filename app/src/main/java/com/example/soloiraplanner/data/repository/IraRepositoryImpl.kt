package com.example.soloiraplanner.data.repository

import com.example.soloiraplanner.data.database.IraDao
import com.example.soloiraplanner.data.database.IraContributionEntity
import com.example.soloiraplanner.domain.repository.IraRepository
import kotlinx.coroutines.flow.Flow
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class IraRepositoryImpl @Inject constructor(
    private val iraDao: IraDao
) : IraRepository {
    override fun getContributions(): Flow<List<IraContributionEntity>> = iraDao.getContributions()

    override suspend fun addContribution(amount: Double, year: Int) {
        iraDao.insertContribution(IraContributionEntity(UUID.randomUUID().toString(), amount, year, System.currentTimeMillis()))
    }
}
