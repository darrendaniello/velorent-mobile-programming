package com.example.velorent;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.velorent.databinding.ActivityVerifyBinding;

public class VerifyActivity extends AppCompatActivity {

    private ActivityVerifyBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityVerifyBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupClickListeners();
    }

    private void setupClickListeners() {

        binding.btnBackVerify.setOnClickListener(v -> {
            finish();
        });

        binding.tvResend.setOnClickListener(v -> {
            // Resend OTP
        });

        binding.btnVerifyContinue.setOnClickListener(v -> {
            // Verify OTP
        });
    }
}