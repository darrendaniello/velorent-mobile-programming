package com.example.velorent;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.velorent.adapter.VehicleAdapter;
import com.example.velorent.database.dbhelper.JsonHelper;
import com.example.velorent.database.model.Vehicle;

import java.util.List;

public class HomeActivity extends BaseActivity {

    @Override protected int getLayoutId() { return R.layout.activity_home; }
    @Override protected int getActiveTab() { return TAB_BROWSE; }
    private RecyclerView rvVehicles;
    private VehicleAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        rvVehicles = findViewById(R.id.rvVehicles);
        List<Vehicle> vehicles = JsonHelper.loadVehicles(this);

        // TEST
        Log.d("JSON test", "Jumlah kendaraan: " + vehicles.size());

        adapter = new VehicleAdapter(vehicles);
        rvVehicles.setLayoutManager(new LinearLayoutManager(this));
        rvVehicles.setAdapter(adapter);
    }
}