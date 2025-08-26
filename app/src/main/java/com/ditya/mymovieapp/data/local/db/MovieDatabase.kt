package com.ditya.mymovieapp.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.ditya.mymovieapp.data.local.dao.MovieDao
import com.ditya.mymovieapp.data.local.dao.RemoteKeysDao
import com.ditya.mymovieapp.data.local.entity.MovieEntity
import com.ditya.mymovieapp.data.local.entity.RemoteKeysEntity

@Database(
    entities = [MovieEntity::class, RemoteKeysEntity::class],
    version = 1,
    exportSchema = false
)
abstract class MovieDatabase : RoomDatabase() {

    abstract fun movieDao(): MovieDao
    abstract fun remoteKeysDao(): RemoteKeysDao

}
