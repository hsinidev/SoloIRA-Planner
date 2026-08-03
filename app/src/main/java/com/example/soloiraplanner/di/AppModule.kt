package com.example.soloiraplanner.di

import android.content.Context
import androidx.room.Room
import com.example.soloiraplanner.data.database.IraDao
import com.example.soloiraplanner.data.database.AppDatabase
import com.example.soloiraplanner.data.repository.IraRepositoryImpl
import com.example.soloiraplanner.domain.repository.IraRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "ira_database"
        ).fallbackToDestructiveMigration().build()
    }

    @Provides
    @Singleton
    fun provideDao(db: AppDatabase): IraDao = db.iraDao()

    @Provides
    @Singleton
    fun provideRepository(impl: IraRepositoryImpl): IraRepository = impl
}
