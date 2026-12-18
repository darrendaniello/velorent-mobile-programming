package com.example.velorent;

import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public abstract class BaseActivity extends AppCompatActivity {

    public static final int TAB_BROWSE = 0;
    public static final int TAB_MY_RENTAL = 1;
    public static final int TAB_PROFILE = 2;

    protected abstract int getLayoutId();
    protected abstract int getActiveTab();

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_base);

        FrameLayout content = findViewById(R.id.contentFrame);
        getLayoutInflater().inflate(getLayoutId(), content, true);

        setupBottomNav();
        setupAppBar();
    }

    private void setupAppBar() {
    }

    private void setupBottomNav() {
        findViewById(R.id.llBrowse).setOnClickListener(v ->
                navigateTo(HomeActivity.class));

        findViewById(R.id.llMyRental).setOnClickListener(v ->
                navigateTo(MyRentalActivity.class));

        findViewById(R.id.llProfile).setOnClickListener(v ->
                navigateTo(ProfileActivity.class));

        highlight(R.id.ivBrowse, R.id.tvBrowse,
                getActiveTab() == TAB_BROWSE);

        highlight(R.id.ivMyRental, R.id.tvMyRental,
                getActiveTab() == TAB_MY_RENTAL);

        highlight(R.id.ivProfile, R.id.tvProfile,
                getActiveTab() == TAB_PROFILE);
    }

    private void highlight(int imageId, int textId, boolean active) {
        ImageView icon = findViewById(imageId);
        TextView label = findViewById(textId);
        if (icon == null || label == null) return;

        int color = ContextCompat.getColor(this,
                active ? R.color.primary_blue : R.color.black);
        icon.setColorFilter(color);
        label.setTextColor(color);
    }

    @SuppressWarnings("deprecation")
    protected void navigateTo(Class<?> target) {
        if (target == getClass()) return;

        Intent intent = new Intent(this, target)
                .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
        overridePendingTransition(0, 0);

        if (!(this instanceof HomeActivity)) {
            finish();
        }
    }
}
