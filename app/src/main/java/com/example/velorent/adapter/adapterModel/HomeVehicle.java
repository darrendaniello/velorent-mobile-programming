package com.example.velorent.adapter.adapterModel;

public class HomeVehicle extends Vehicle{
    private String status;
    private String vehicleType;
    private double pricePerDay;
    public HomeVehicle(
            Integer vahicleId,
            String image,
            String vehicleName,
            String vehicleBrand,
            String status,
            String vehicleType,
            double pricePerDay

    ) {
        super(vahicleId, vehicleName, vehicleBrand, image);
        this.status = status;
        this.vehicleType = vehicleType;
        this.pricePerDay = pricePerDay;
    }

    public String getStatus() {
        return status;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }
}
