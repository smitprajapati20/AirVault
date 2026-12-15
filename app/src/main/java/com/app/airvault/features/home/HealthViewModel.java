package com.app.airvault.features.home;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.app.airvault.models.HealthResponse;
import com.app.airvault.services.ApiService;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HealthViewModel extends ViewModel {
    private final MutableLiveData<String> status = new MutableLiveData<>("Not checked");

    public LiveData<String> getStatus() {
        return status;
    }

    public void check(ApiService api) {
        status.setValue("Checking...");
        api.getHealth().enqueue(new Callback<HealthResponse>() {
            @Override
            public void onResponse(@NonNull Call<HealthResponse> call,
                                   @NonNull Response<HealthResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    status.postValue("Backend OK: " + response.body().getStatus());
                } else {
                    status.postValue("Backend error: HTTP " + response.code());
                }
            }

            @Override
            public void onFailure(@NonNull Call<HealthResponse> call, @NonNull Throwable t) {
                status.postValue("Unreachable: " + t.getMessage());
            }
        });
    }
}