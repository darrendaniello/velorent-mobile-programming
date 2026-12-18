package com.example.velorent.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.velorent.MyRentalActivity;
import com.example.velorent.R;
import com.example.velorent.database.model.Vehicle;
import com.google.android.material.button.MaterialButton;

import java.util.List;
import java.util.Locale;

public class VehicleAdapter extends RecyclerView.Adapter<VehicleAdapter.vehicleViewHolder> {
    private List<Vehicle> vehicleList;

    public VehicleAdapter(List<Vehicle> vehicleList) {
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
        Vehicle vehicle = vehicleList.get(position);
        Context context = holder.itemView.getContext();

        int resId = context.getResources().getIdentifier(
                vehicle.getImage(), "drawable", context.getPackageName()
        );

        Glide.with(context)
                .load(resId != 0 ? resId : R.drawable.ic_launcher_foreground)
                .centerInside()
                .into(holder.ivVehicle);

        holder.tvVehicleName.setText(vehicle.getModelName());
        holder.tvVehicleType.setText(vehicle.getType());
        holder.tvVehiclePrice.setText(
                String.format(
                        Locale.forLanguageTag("id-ID"),
                        "Rp %,d / day",
                        vehicle.getPricePerDay()
                )
        );
        holder.btnRent.setOnClickListener(v ->
                context.startActivity(MyRentalActivity.createIntent(context, vehicle)));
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
