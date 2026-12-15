package com.app.airvault.core;

import android.app.Application;

import com.app.airvault.core.database.AppDatabase;
import com.app.airvault.core.storage.SecureStorage;
import com.app.airvault.services.ApiClient;

public class AirVaultApp extends Application {
    private SecureStorage secureStorage;
    private ApiClient apiClient;
    private AppDatabase database;

    @Override
    public void onCreate() {
        super.onCreate();
        secureStorage = new SecureStorage(this);
        database = AppDatabase.getInstance(this);
        apiClient = new ApiClient(secureStorage);
    }

    public SecureStorage getSecureStorage() { return secureStorage; }
    public ApiClient getApiClient() { return apiClient; }
    public AppDatabase getDatabase() { return database; }
}