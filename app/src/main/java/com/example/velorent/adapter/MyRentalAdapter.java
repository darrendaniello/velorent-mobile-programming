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
import com.example.velorent.R;
import com.example.velorent.adapter.adapterModel.MyRental;
import com.google.android.material.button.MaterialButton;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public class MyRentalAdapter extends RecyclerView.Adapter<MyRentalAdapter.MyRentalViewHolder> {
    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("d MMM yyyy", Locale.ENGLISH);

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
        
        Context context = holder.itemView.getContext();
        int resId = context.getResources().getIdentifier(
                rental.getImage(), "drawable", context.getPackageName()
        );
        Glide.with(context)
                .load(resId != 0 ? resId : R.drawable.ic_launcher_foreground)
                .centerInside()
                .into(holder.ivVehicle);

        holder.tvRentalStatus.setText(rental.getRentalStatus());
        holder.tvVehicleName.setText(rental.getVehicleName());

        holder.tvStartDate.setText(rental.getStartDate().format(DATE_FORMAT));
        holder.tvEndDate.setText(rental.getEndDate().format(DATE_FORMAT));

        int days = rental.getDuration();
        holder.tvDuration.setText(days + (days == 1 ? " day" : " days"));

        holder.btnUpdateDuration.setOnClickListener(v -> {
           // context.startActivity(MyRentalActivity.createIntent(context, updateDuration = true, rental)); ini nguwawor cik, aku asal aja hehe -farrel
        });

        holder.btnCancelRental.setOnClickListener(v -> {
           // context.startActivity(MyRentalActivity.createIntent(context, cancelRental = true, rental)); ini nguwawor cik, aku asal aja hehe -farrel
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
