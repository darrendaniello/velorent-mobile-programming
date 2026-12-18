package com.example.velorent.database.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.view.contentcapture.ContentCaptureCondition;

import com.example.velorent.database.dbhelper.DatabaseHelper;
import com.example.velorent.database.model.Rental;

import java.util.ArrayList;
import java.util.List;

public class RentalDAO {
    private final DatabaseHelper dbHelper;


    public RentalDAO(DatabaseHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

    public long newRental(
            String rentalId,
            String vehicleId,
            String duration,
            String startDate,
            String status
    ){
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(DatabaseHelper.RENTAL_ID, rentalId);
        values.put(DatabaseHelper.VEHICLE_ID, vehicleId);
        values.put(DatabaseHelper.RENTAL_DURATION, duration);
        values.put(DatabaseHelper.RENTAL_START_DATE, startDate);
        values.put(DatabaseHelper.RENTAL_STATUS, status);

        return db.insert(DatabaseHelper.TABLE_RENTAL, null, values);
    }

    public long newRental(long vehicleId, int duration, String startDate, String status) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(DatabaseHelper.RENTAL_VEHICLE_ID, vehicleId);
        values.put(DatabaseHelper.RENTAL_DURATION, duration);
        values.put(DatabaseHelper.RENTAL_START_DATE, startDate);
        values.put(DatabaseHelper.RENTAL_STATUS, status);

        return db.insert(DatabaseHelper.TABLE_RENTAL, null, values);
    }

    public List<Rental> getAllRental(){
        return queryRentals(null, null);
    }

    public List<Rental> getRentalsByStatus(String status) {
        return queryRentals(DatabaseHelper.RENTAL_STATUS + " = ?", new String[]{status});
    }

    private List<Rental> queryRentals(String selection, String[] selectionArgs) {
        List<Rental> rentalList = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        String orderBy = DatabaseHelper.RENTAL_ID + " DESC";

        try (Cursor cursor = db.query(
                DatabaseHelper.TABLE_RENTAL,
                null,
                selection,
                selectionArgs,
                null,
                null,
                orderBy
        )){
            if(cursor.moveToFirst()){
                do{
                    rentalList.add(mapCursorToRental(cursor));
                } while(cursor.moveToNext());
            }
        }
        return rentalList;
    }

    private Rental mapCursorToRental(Cursor cursor) {
        Rental rental = new Rental();
        rental.setRentalId(cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.RENTAL_ID)));
        rental.setVehicleId(cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.RENTAL_VEHICLE_ID)));
        rental.setStartDate(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.RENTAL_START_DATE)));
        rental.setDuration(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.RENTAL_DURATION)));
        rental.setStatus(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.RENTAL_STATUS)));
        return rental;
    }
}
