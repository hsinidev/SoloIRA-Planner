package com.example.soloiraplanner.data.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "ira_contributions")
data class IraContributionEntity(
    @PrimaryKey val id: String,
    val amount: Double,
    val taxYear: Int,
    val timestamp: Long
)

@Dao
interface IraDao {
    @Query("SELECT * FROM ira_contributions ORDER BY timestamp DESC")
    fun getContributions(): Flow<List<IraContributionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertContribution(contrib: IraContributionEntity)
}

@Database(entities = [IraContributionEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun iraDao(): IraDao
}
