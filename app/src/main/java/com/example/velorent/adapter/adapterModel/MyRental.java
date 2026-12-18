package com.example.velorent.adapter.adapterModel;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class MyRental extends Vehicle{
    private long rentalId;
    private String rentalStatus;
    private LocalDate startDate, endDate;
    public MyRental(Integer vahicleId, String image, String vehicleName, String vehicleBrand, LocalDate startDate, LocalDate endDate, String rentalStatus) {
        super(vahicleId, image, vehicleName, vehicleBrand);
        this.startDate = startDate;
        this.endDate = endDate;
        this.rentalStatus = rentalStatus;
    }

    public Long getRentalId() {
        return rentalId;
    }

    public void setRentalId(Long rentalId) {
        this.rentalId = rentalId;
    }
    public String getRentalStatus() {
        return rentalStatus;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public int getDuration() {
        return (int) ChronoUnit.DAYS.between(startDate, endDate);
    }
}
