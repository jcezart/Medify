package com.juliocezar.medify.data.di

import android.content.Context
import androidx.room.Room
import com.juliocezar.medify.data.database.MedDAO
import com.juliocezar.medify.data.database.MedDataBase
import com.juliocezar.medify.data.repository.MedRepositoryImpl
import com.juliocezar.medify.domain.repository.MedRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule{
    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): MedDataBase {
        return Room.databaseBuilder(
            context,
            MedDataBase::class.java,
            "app_database"
        ).build()
    }
}

@Provides
@Singleton
fun provideMedDao(dataBase: MedDataBase): MedDAO {
    return dataBase.medDao()
}

@Provides
@Singleton
fun provideMedRepository(
    medDao: MedDAO
): MedRepository {
    return MedRepositoryImpl(medDao)
}