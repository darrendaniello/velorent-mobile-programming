package com.example.velorent;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class VerifyActivity extends AppCompatActivity implements View.OnClickListener {

    Button btnVerify;
    EditText et0tp1, et0tp2, et0tp3, et0tp4;
    TextView tvResend, btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_verify);

        et0tp1 = findViewById(R.id.etOtp1);
        et0tp2 = findViewById(R.id.etOtp2);
        et0tp3 = findViewById(R.id.etOtp3);
        et0tp4 = findViewById(R.id.etOtp4);
        tvResend = findViewById(R.id.tvResend);
        btnBack = findViewById(R.id.btnBackVerify);
        btnVerify = findViewById(R.id.btnVerifyContinue);

        setUpAutoMove(et0tp1, et0tp2);
        setUpAutoMove(et0tp2, et0tp3);
        setUpAutoMove(et0tp3, et0tp4);

        btnBack.setOnClickListener(this);
        tvResend.setOnClickListener(this);
        btnVerify.setOnClickListener(this);
   }

    private void setUpAutoMove(EditText current, EditText next) {
        current.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {}

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if(s.length() == 1){
                    next.requestFocus();
                }
            }
        });
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if(id == R.id.btnBackVerify){
            finish();
        } else if(id == R.id.tvResend){
            Toast.makeText(this, "Kode OTP baru telah dikirim!", Toast.LENGTH_SHORT).show();
        } else if(id == R.id.btnVerifyContinue) {
            String code = String.format("%s%s%s%s",
                    et0tp1.getText().toString(),
                    et0tp2.getText().toString(),
                    et0tp3.getText().toString(),
                    et0tp4.getText().toString()
            );

            if(code.length() < 4){
                Toast.makeText(this, "Masukan 4 digit kode verifikasi!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Verifikasi berhasil!", Toast.LENGTH_SHORT).show();
                var intent = new Intent(this, HomeActivity.class);
                startActivity(intent);
                finish();
            }
        }
    }
}