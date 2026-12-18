package com.example.velorent;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

public class ProfileActivity extends BaseActivity {

    private static final String SUPPORT_EMAIL = "support@velorent.example";

    @Override protected int getLayoutId() { return R.layout.activity_profile; }
    @Override protected int getActiveTab() { return TAB_PROFILE; }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        click(R.id.llRentalHistory, v ->
                startActivity(new Intent(this, RentalHistoryActivity.class)));
        click(R.id.llStoreLocation, v ->
                startActivity(new Intent(this, LocationActivity.class)));

        click(R.id.llHelpSupport, v -> openSupportEmail());

        click(R.id.llPaymentMethods, v -> comingSoon("Payment Methods"));
        click(R.id.llDriverDocuments, v -> comingSoon("Driver Documents"));
        click(R.id.btnLogout, v -> comingSoon("Logout (belum ada halaman Login)"));
    }

    private void click(int viewId, View.OnClickListener listener) {
        View view = findViewById(viewId);
        if (view != null) view.setOnClickListener(listener);
    }

    private void openSupportEmail() {
        Intent email = new Intent(Intent.ACTION_SENDTO);
        email.setData(Uri.parse("mailto:"));
        email.putExtra(Intent.EXTRA_EMAIL, new String[]{SUPPORT_EMAIL});
        email.putExtra(Intent.EXTRA_SUBJECT, "VeloRent Support Request");
        try {
            startActivity(email);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "No email app found", Toast.LENGTH_SHORT).show();
        }
    }

    private void comingSoon(String feature) {
        Toast.makeText(this, feature + " coming soon", Toast.LENGTH_SHORT).show();
    }
}