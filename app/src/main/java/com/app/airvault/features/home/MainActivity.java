package com.app.airvault.features.home;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.app.airvault.R;
import com.app.airvault.core.AirVaultApp;
import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView statusText = findViewById(R.id.txtStatus);
        MaterialButton checkButton = findViewById(R.id.btnCheck);

        HealthViewModel viewModel = new ViewModelProvider(this).get(HealthViewModel.class);
        AirVaultApp app = (AirVaultApp) getApplication();

        viewModel.getStatus().observe(this, statusText::setText);
        checkButton.setOnClickListener(v ->
                viewModel.check(app.getApiClient().getApiService()));
    }
}