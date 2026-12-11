package com.example.velorent.database.dao;

import static com.google.gson.internal.$Gson$Types.arrayOf;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.velorent.database.dbhelper.DatabaseHelper;
import com.example.velorent.database.model.Vehicle;

import java.util.ArrayList;
import java.util.List;

public class VehicleDAO {
    private final DatabaseHelper dbHelper;

    public VehicleDAO(DatabaseHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

    public Long insertVehicle(
            String vehicleId,
            String modelName,
            String type,
            String brand,
            int pricePerDay,
            String transmission,
            String image,
            String description
    ) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(DatabaseHelper.VEHICLE_ID, vehicleId);
        values.put(DatabaseHelper.VEHICLE_MODEL, modelName);
        values.put(DatabaseHelper.VEHICLE_TYPE, type);
        values.put(DatabaseHelper.VEHICLE_BRAND, brand);
        values.put(DatabaseHelper.VEHICLE_PRICE_PER_DAY, pricePerDay);
        values.put(DatabaseHelper.VEHICLE_TRANSMISSION, transmission);
        values.put(DatabaseHelper.VEHICLE_IMAGE, image);
        values.put(DatabaseHelper.VEHICLE_DESC, description);

        return db.insert(DatabaseHelper.TABLE_VEHICLE, null, values);
    }

    public Vehicle getVehicleById(Long vehicleId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        String query = "SELECT * FROM " + DatabaseHelper.TABLE_VEHICLE + " WHERE " + DatabaseHelper.VEHICLE_ID + " = ?";
        String[] selectionArgs = {String.valueOf(vehicleId)};

        try (Cursor cursor = db.query(
                DatabaseHelper.TABLE_VEHICLE,
                null,
                query,
                selectionArgs,
                null,
                null,
                null
        )) {
            if (cursor.moveToNext()) {
                return mapCursorToVehicle(cursor);
            }
        }
        return null;
    }

    public List<Vehicle> getAllVehicle() {
        List<Vehicle> vehicleList = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        String orderBy = DatabaseHelper.VEHICLE_ID + " DESC";

        try (Cursor cursor = db.query(
                DatabaseHelper.TABLE_VEHICLE,
                null,
                null,
                null,
                null,
                null,
                orderBy
        )) {
            if (cursor.moveToFirst()) {
                do {
                    vehicleList.add(mapCursorToVehicle(cursor));
                } while (cursor.moveToNext());
            }
        }
        return null;
    }

    private Vehicle mapCursorToVehicle(Cursor cursor) {
        Vehicle vehicle = new Vehicle();

        vehicle.setVehicleId(cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.VEHICLE_ID)));
        vehicle.setBrand(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.VEHICLE_BRAND)));
        vehicle.setModelName(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.VEHICLE_MODEL)));
        vehicle.setType(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.VEHICLE_TYPE)));
        vehicle.setPricePerDay(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.VEHICLE_PRICE_PER_DAY)));
        vehicle.setTransmission(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.VEHICLE_TRANSMISSION)));
        vehicle.setImage(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.VEHICLE_IMAGE)));
        vehicle.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.VEHICLE_DESC)));

        return vehicle;
    }
}
