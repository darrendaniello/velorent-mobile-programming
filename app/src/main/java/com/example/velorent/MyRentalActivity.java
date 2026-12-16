package com.example.velorent;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.velorent.adapter.MyRentalAdapter;
import com.example.velorent.adapter.adapterModel.MyRental;
import com.example.velorent.database.dao.RentalDAO;
import com.example.velorent.database.dao.VehicleDAO;
import com.example.velorent.database.dbhelper.DatabaseHelper;
import com.example.velorent.database.model.Rental;
import com.example.velorent.database.model.Vehicle;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class MyRentalActivity extends BaseActivity {

    private static final int DEFAULT_DURATION_DAYS = 1;

    @Override protected int getLayoutId() { return R.layout.activity_my_rentals; }
    @Override protected int getActiveTab() { return TAB_MY_RENTAL; }

    public static Intent createIntent(Context context, Vehicle vehicle) {
        Intent intent = new Intent(context, MyRentalActivity.class);
        intent.putExtra(IntentKeys.EXTRA_VEHICLE_ID,
                vehicle.getVehicleId() != null ? vehicle.getVehicleId() : -1L);
        intent.putExtra(IntentKeys.EXTRA_VEHICLE_NAME,
                vehicle.getBrand() + " " + vehicle.getModelName());
        return intent;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        RecyclerView rvMyRentals = findViewById(R.id.rvMyRentals);
        rvMyRentals.setLayoutManager(new LinearLayoutManager(this));
        if (savedInstanceState == null) {
            saveIncomingRental();
        }

        showActiveRentals(rvMyRentals);
        findViewById(R.id.btnBackToHome).setOnClickListener(v -> navigateTo(HomeActivity.class));
    }

    private void saveIncomingRental() {
        Intent intent = getIntent();
        long vehicleId = intent.getLongExtra(IntentKeys.EXTRA_VEHICLE_ID, -1L);
        if (vehicleId < 0) return;

        RentalDAO rentalDAO = new RentalDAO(DatabaseHelper.getInstance(this));
        long rentalId = rentalDAO.newRental(
                vehicleId,
                DEFAULT_DURATION_DAYS,
                LocalDate.now().toString(),
                Rental.STATUS_ACTIVE
        );

        String name = intent.getStringExtra(IntentKeys.EXTRA_VEHICLE_NAME);
        if (rentalId == -1) {
            Toast.makeText(this, "Failed to save rental", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, name + " rented for " + DEFAULT_DURATION_DAYS + " day",
                    Toast.LENGTH_SHORT).show();
        }
    }

    private void showActiveRentals(RecyclerView rvMyRentals) {
        DatabaseHelper helper = DatabaseHelper.getInstance(this);
        RentalDAO rentalDAO = new RentalDAO(helper);
        VehicleDAO vehicleDAO = new VehicleDAO(helper);

        List<MyRental> items = new ArrayList<>();
        for (Rental rental : rentalDAO.getRentalsByStatus(Rental.STATUS_ACTIVE)) {
            Vehicle vehicle = vehicleDAO.getVehicleById(rental.getVehicleId());
            if (vehicle == null) continue;

            try {
                LocalDate start = LocalDate.parse(rental.getStartDate());
                MyRental item = new MyRental(
                        rental.getVehicleId().intValue(),
                        vehicle.getImage(),
                        vehicle.getBrand() + " " + vehicle.getModelName(),
                        vehicle.getBrand(),
                        start,
                        start.plusDays(rental.getDuration()),
                        "ACTIVE RENTAL"
                );
                item.setRentalId(rental.getRentalId());
                items.add(item);
            } catch (DateTimeParseException e) {
                
            }
        }

        rvMyRentals.setAdapter(new MyRentalAdapter(items));

        TextView tvEmpty = findViewById(R.id.tvEmptyRental);
        tvEmpty.setVisibility(items.isEmpty() ? View.VISIBLE : View.GONE);
    }
}
