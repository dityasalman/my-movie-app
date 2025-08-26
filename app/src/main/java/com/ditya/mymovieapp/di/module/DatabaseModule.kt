package com.ditya.mymovieapp.di.module

import android.app.Application
import androidx.room.Room
import com.ditya.mymovieapp.data.local.dao.MovieDao
import com.ditya.mymovieapp.data.local.dao.RemoteKeysDao
import com.ditya.mymovieapp.data.local.db.MovieDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideMovieDatabase(app: Application): MovieDatabase {
        return Room.databaseBuilder(
            app,
            MovieDatabase::class.java,
            "movie_db"
        ).build()
    }

    @Provides
    fun provideMovieDao(database: MovieDatabase): MovieDao {
        return database.movieDao()
    }

    @Provides
    fun provideRemoteKeysDao(database: MovieDatabase): RemoteKeysDao {
        return database.remoteKeysDao()
    }
}