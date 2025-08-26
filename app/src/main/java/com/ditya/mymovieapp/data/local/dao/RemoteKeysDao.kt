package com.ditya.mymovieapp.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.ditya.mymovieapp.data.local.entity.RemoteKeysEntity

@Dao
interface RemoteKeysDao {

    @Upsert
    fun upsertAll(remoteKeys: List<RemoteKeysEntity>)

    @Query("SELECT * FROM remote_keys WHERE movieId = :movieId")
    fun remoteKeysByMovieId(movieId: Int): RemoteKeysEntity?

    @Query("DELETE FROM remote_keys")
    fun clearRemoteKeys()

}