package com.app.airvault.core.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

@Dao
public interface CacheDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void put(CacheEntry entry);

    @Query("SELECT * FROM cache WHERE `key` = :key LIMIT 1")
    CacheEntry get(String key);

    @Query("DELETE FROM cache WHERE `key` = :key")
    void remove(String key);
}