
package com.example.velorent.database.model;

import java.util.ArrayList;
import java.util.List;

public class RentalData {

    public static List<Rental> getRentals() {
        List<Rental> rentals = new ArrayList<>();

        rentals.add(createRental(1L, 1L, 1L, 3, "2026-12-01", "Completed"));
        rentals.add(createRental(2L, 2L, 6L, 2, "2026-12-02", "Completed"));
        rentals.add(createRental(3L, 3L, 3L, 5, "2026-12-03", "Active"));
        rentals.add(createRental(4L, 4L, 2L, 1, "2026-12-04", "Completed"));
        rentals.add(createRental(5L, 5L, 5L, 4, "2026-12-05", "Cancelled"));
        rentals.add(createRental(6L, 6L, 7L, 3, "2026-12-06", "Active"));
        rentals.add(createRental(7L, 7L, 4L, 2, "2026-12-07", "Pending"));
        rentals.add(createRental(8L, 8L, 8L, 1, "2026-12-08", "Confirmed"));
        rentals.add(createRental(9L, 9L, 9L, 6, "2026-12-09", "Pending"));
        rentals.add(createRental(10L, 10L, 10L, 2, "2026-12-10", "Confirmed"));

        return rentals;
    }

    private static Rental createRental(
            Long rentalId,
            Long vehicleId,
            Long userId,
            int duration,
            String startDate,
            String status
    ) {
        Rental rental = new Rental();

        rental.setRentalId(rentalId);
        rental.setVehicleId(vehicleId);
        rental.setUserId(userId);
        rental.setDuration(duration);
        rental.setStartDate(startDate);
        rental.setStatus(status);

        return rental;
    }
}
