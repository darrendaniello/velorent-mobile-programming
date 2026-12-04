package com.example.velorent.adapter.adapterModel;

public class Vehicle {
    private Integer vahicleId;
    private String image;
    private String vehicleName;
    private String vehicleBrand;

    public Vehicle(
            Integer vahicleId,
            String image,
            String vehicleName,
            String vehicleBrand
    ) {
        this.vahicleId = vahicleId;
        this.vehicleName = vehicleName;
        this.vehicleBrand = vehicleBrand;
        this.image = image;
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

    public String getImage() {
        return image;
    }
}
