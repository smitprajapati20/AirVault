package com.airvault.app.core.network;

import androidx.annotation.NonNull;

import com.app.airvault.core.storage.SecureStorage;

import java.io.IOException;

import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

public class AuthInterceptor implements Interceptor {
    private final SecureStorage secureStorage;

    public AuthInterceptor(SecureStorage secureStorage) {
        this.secureStorage = secureStorage;
    }

    @NonNull
    @Override
    public Response intercept(@NonNull Chain chain) throws IOException {
        Request original = chain.request();
        String token = secureStorage.getToken();
        if (token == null || token.isEmpty()) {
            return chain.proceed(original);
        }
        Request authed = original.newBuilder()
                .header("Authorization", "Bearer " + token)
                .build();
        return chain.proceed(authed);
    }
}