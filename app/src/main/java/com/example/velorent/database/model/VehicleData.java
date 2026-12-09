package com.example.velorent.database.model;

import com.example.velorent.R;

import java.util.ArrayList;
import java.util.List;

public class VehicleData {
    private static Vehicle createVehicle(
            Long vehicleId,
            String modelName,
            String type,
            String brand,
            int pricePerDay,
            String transmission,
            int image,
            String description
    ) {
        Vehicle vehicle = new Vehicle();

        vehicle.setVehicleId(vehicleId);
        vehicle.setModelName(modelName);
        vehicle.setType(type);
        vehicle.setBrand(brand);
        vehicle.setPricePerDay(pricePerDay);
        vehicle.setTransmission(transmission);
        vehicle.setImage(image);
        vehicle.setDescription(description);

        return vehicle;
    }

    public static List<Vehicle> getVehicles() {
        List<Vehicle> vehicles = new ArrayList<>();

        vehicles.add(createVehicle(1L, "Avanza", "Car", "Toyota", 250000, "Manual", R.drawable.img_car_avanza, "Family MPV with spacious interior."));
        vehicles.add(createVehicle(2L, "Brio", "Car", "Honda", 200000, "Automatic", R.drawable.img_car_brio, "Compact city car with fuel efficiency."));
        vehicles.add(createVehicle(3L, "Xpander", "Car", "Mitsubishi", 350000, "Automatic", R.drawable.img_car_xpander, "Comfortable MPV for family trips."));
        vehicles.add(createVehicle(4L, "Innova Zenix", "Car", "Toyota", 450000, "Automatic", R.drawable.img_car_inova, "Premium MPV with spacious cabin."));
        vehicles.add(createVehicle(5L, "Fortuner", "Car", "Toyota", 650000, "Automatic", R.drawable.img_car_fortuner, "Premium SUV for long-distance travel."));
        vehicles.add(createVehicle(6L, "Vario 160", "Motorcycle", "Honda", 100000, "Automatic", R.drawable.img_motorcycle_vario, "Stylish scooter for daily transportation."));
        vehicles.add(createVehicle(7L, "NMAX", "Motorcycle", "Yamaha", 120000, "Automatic", R.drawable.img_motorcycle_nmax, "Comfortable maxi scooter."));
        vehicles.add(createVehicle(8L, "PCX 160", "Motorcycle", "Honda", 125000, "Automatic", R.drawable.img_motorcycle_pcx, "Premium scooter with modern design."));
        vehicles.add(createVehicle(9L, "Ertiga", "Car", "Suzuki", 275000, "Manual", R.drawable.img_car_ertiga, "Practical MPV for family use."));
        vehicles.add(createVehicle(10L, "Pajero Sport", "Car", "Mitsubishi", 700000, "Automatic", R.drawable.img_car_pajero, "Powerful SUV with premium comfort."));

        return vehicles;
    }
}
