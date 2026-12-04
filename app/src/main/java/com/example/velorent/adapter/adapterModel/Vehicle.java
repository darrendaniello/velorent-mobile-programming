package com.example.velorent.adapter.adapterModel;

public class Vehicle {
    private Integer vahicleId;
    private String vehicleName;
    private String vehicleBrand;
    private String vehicleType;
    private double pricePerDay;
    private String transmission;
    private String image;
    private String description;

    public Vehicle(
            Integer vahicleId,
            String vehicleName,
            String vehicleBrand,
            String vehicleType,
            double pricePerDay,
            String transmission,
            String image,
            String description
    ) {
        this.vahicleId = vahicleId;
        this.vehicleName = vehicleName;
        this.vehicleBrand = vehicleBrand;
        this.vehicleType = vehicleType;
        this.pricePerDay = pricePerDay;
        this.transmission = transmission;
        this.image = image;
        this.description = description;
    }

    public Integer getVahicleId() {
        return vahicleId;
    }

    public String getVehicleName() {
        return vehicleName;
    }

    public String getVehicleBrand() {
        return vehicleBrand;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public String getTransmission() {
        return transmission;
    }

    public String getImage() {
        return image;
    }

    public String getDescription() {
        return description;
    }
}
