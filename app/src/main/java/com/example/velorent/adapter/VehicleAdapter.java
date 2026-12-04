package com.example.velorent.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.velorent.R;
import com.example.velorent.adapter.adapterModel.HomeVehicle;
import com.example.velorent.adapter.adapterModel.Vehicle;
import com.google.android.material.button.MaterialButton;

import java.util.List;

public class VehicleAdapter extends RecyclerView.Adapter<VehicleAdapter.vehicleViewHolder> {
    private List<HomeVehicle> vehicleList;

    public VehicleAdapter(List<HomeVehicle> vehicleList) {
        this.vehicleList = vehicleList;
    }

    @NonNull
    @Override
    public VehicleAdapter.vehicleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_vehicle, parent, false);
        return new vehicleViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VehicleAdapter.vehicleViewHolder holder, int position) {
        HomeVehicle vehicle = vehicleList.get(position);

        Glide.with(holder.itemView.getContext())
                .load(vehicle.getImage())
                .centerInside()
                .into(holder.ivVehicle);

        holder.tvVehicleName.setText(vehicle.getVehicleName());
        holder.tvVehicleType.setText(vehicle.getVehicleType());
        holder.tvVehiclePrice.setText(
                String.format(
                        new java.util.Locale("id", "ID"),
                        "Rp %,.0f / day",
                        vehicle.getPricePerDay()
                )
        );
        holder.btnRent.setOnClickListener(v -> {
            // TODO Isi function button
        });
    }

    @Override
    public int getItemCount() {
        return vehicleList.size();
    }

    public static class vehicleViewHolder extends RecyclerView.ViewHolder{
        TextView tvStatus, tvVehicleName, tvVehicleType, tvVehiclePrice;
        ImageView ivVehicle;
        MaterialButton btnRent;
        public vehicleViewHolder(@NonNull View itemView) {
            super(itemView);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            tvVehicleName = itemView.findViewById(R.id.tvVehicleName);
            tvVehicleType = itemView.findViewById(R.id.tvVehicleType);
            tvVehiclePrice = itemView.findViewById(R.id.tvVehiclePrice);
            ivVehicle = itemView.findViewById(R.id.ivVehicle);
            btnRent = itemView.findViewById(R.id.btnRent);
        }
    }
}
