package com.app.airvault.services;

import com.app.airvault.BuildConfig;
import com.app.airvault.core.Constants;
import com.airvault.app.core.network.AuthInterceptor;
import com.app.airvault.core.storage.SecureStorage;

import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {
    private final ApiService apiService;

    public ApiClient(SecureStorage secureStorage) {
        OkHttpClient.Builder client = new OkHttpClient.Builder()
                .connectTimeout(Constants.TIMEOUT_SECONDS, TimeUnit.SECONDS)
                .readTimeout(Constants.TIMEOUT_SECONDS, TimeUnit.SECONDS)
                .writeTimeout(Constants.TIMEOUT_SECONDS, TimeUnit.SECONDS)
                .addInterceptor(new AuthInterceptor(secureStorage));

        if (BuildConfig.DEBUG) {
            // BASIC only: never log headers/bodies, the Bearer token is in them
            HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
            logging.setLevel(HttpLoggingInterceptor.Level.BASIC);
            client.addInterceptor(logging);
        }

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(Constants.BASE_URL)
                .client(client.build())
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        apiService = retrofit.create(ApiService.class);
    }

    public ApiService getApiService() {
        return apiService;
    }
}