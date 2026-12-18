package com.example.velorent;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RentalHistoryActivity extends BaseActivity {

    @Override protected int getLayoutId() { return R.layout.activity_rental_history; }
    @Override protected int getActiveTab() { return TAB_PROFILE; }
}
