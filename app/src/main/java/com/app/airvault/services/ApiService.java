package com.app.airvault.services;

import com.app.airvault.models.HealthResponse;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {
    @GET("api/v1/health")
    Call<HealthResponse> getHealth();
}