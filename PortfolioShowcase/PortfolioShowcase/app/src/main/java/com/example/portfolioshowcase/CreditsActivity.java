package com.example.portfolioshowcase;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.portfolioshowcase.databinding.ActivityCreditsBinding;

public class CreditsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityCreditsBinding binding = ActivityCreditsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        binding.back.setOnClickListener(v -> finish());
    }
}
