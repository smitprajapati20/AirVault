package com.app.airvault.core.database;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "cache")
public class CacheEntry {
    @PrimaryKey
    @NonNull
    public String key;
    public String value;

    public CacheEntry(@NonNull String key, String value) {
        this.key = key;
        this.value = value;
    }
}