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
import com.example.velorent.adapter.adapterModel.MyRental;
import com.google.android.material.button.MaterialButton;

import java.util.List;

public class MyRentalAdapter extends RecyclerView.Adapter<MyRentalAdapter.MyRentalViewHolder> {
    private List<MyRental> myRentals;

    public MyRentalAdapter(List<MyRental> myRentals) {
        this.myRentals = myRentals;
    }

    @NonNull
    @Override
    public MyRentalAdapter.MyRentalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_my_rental, parent, false);
        return new MyRentalViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyRentalAdapter.MyRentalViewHolder holder, int position) {
        MyRental rental = myRentals.get(position);

        Glide.with(holder.itemView.getContext())
                .load(rental.getImage())
                .centerInside()
                .into(holder.ivVehicle);

        holder.tvRentalStatus.setText(rental.getRentalStatus());
        holder.tvVehicleName.setText(rental.getVehicleName());

        holder.tvStartDate.setText(rental.getStartDate().toString());
        holder.tvEndDate.setText(rental.getEndDate().toString());

        holder.tvDuration.setText(rental.getDuration() + " days");

        holder.btnUpdateDuration.setOnClickListener(v -> {
            // TODO: Update rental duration
        });

        holder.btnCancelRental.setOnClickListener(v -> {
            // TODO: Cancel rental
        });
    }

    @Override
    public int getItemCount() {
        return myRentals.size();
    }

    public static class MyRentalViewHolder extends RecyclerView.ViewHolder {
        TextView tvRentalStatus, tvVehicleName, tvStartDate, tvDuration, tvEndDate;
        ImageView ivVehicle;
        MaterialButton btnUpdateDuration, btnCancelRental;

        public MyRentalViewHolder(@NonNull View itemView) {
            super(itemView);
            tvRentalStatus = itemView.findViewById(R.id.tvRentalStatus);
            tvVehicleName = itemView.findViewById(R.id.tvVehicleName);

            ivVehicle = itemView.findViewById(R.id.ivVehicleImage);

            tvStartDate = itemView.findViewById(R.id.tvStartDate);
            tvDuration = itemView.findViewById(R.id.tvDuration);
            tvEndDate = itemView.findViewById(R.id.tvEndDate);

            btnUpdateDuration = itemView.findViewById(R.id.btnUpdateDuration);
            btnCancelRental = itemView.findViewById(R.id.btnCancelRental);
        }
    }
}
