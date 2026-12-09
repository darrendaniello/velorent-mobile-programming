package com.example.velorent.database.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.velorent.database.dbhelper.DatabaseHelper;
import com.example.velorent.database.model.Receipt;

import java.util.ArrayList;
import java.util.List;

public class RecieptDAO {

    private final DatabaseHelper dbHelper;


    public RecieptDAO(Context context) {
        this.dbHelper = new DatabaseHelper(context);
    }

    public long newReciept(
            String recieptNumber,
            String vehicleId,
            String vehicleBrand,
            String vehicleModel,
            String purchaseDate,
            int unitPrice,
            int quantity,
            String notes
    ) {
        int safeQuantity = Math.max(1, quantity);
        int totalPrice = unitPrice * safeQuantity;

        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.RECIEPT_NUMBER, recieptNumber);
        values.put(DatabaseHelper.VEHICLE_ID, vehicleId);
        values.put(DatabaseHelper.VEHICLE_BRAND, vehicleBrand);
        values.put(DatabaseHelper.VEHICLE_MODEL, vehicleModel);
        values.put(DatabaseHelper.PURCHASE_DATE, purchaseDate);
        values.put(DatabaseHelper.UNIT_PRICE, unitPrice);
        values.put(DatabaseHelper.QUANTITY, safeQuantity);
        values.put(DatabaseHelper.TOTAL_PRICE, totalPrice);
        values.put(DatabaseHelper.NOTES, notes);

        return db.insert(DatabaseHelper.TABLE_RECIEPT, null, values);
    }

    public List<Receipt> getAllReceipts() {
        List<Receipt> receipts = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        String orderBy = DatabaseHelper.RECIEPT_ID + " DESC";

        try (Cursor cursor = db.query(
                DatabaseHelper.TABLE_RECIEPT,
                null,
                null,
                null,
                null,
                null,
                orderBy
        )) {
            if (cursor.moveToFirst()) {
                do {
                    receipts.add(mapCursorToReciept(cursor));
                } while (cursor.moveToNext());
            }
        }
        return null;
    }

    public int deleteReceipt(long recieptId){
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        String whereClause = DatabaseHelper.RECIEPT_ID + " = ?";
        String[] whereArgs = {String.valueOf(recieptId)};
        return db.delete(DatabaseHelper.TABLE_RECIEPT, whereClause, whereArgs);
    }

    private Receipt mapCursorToReciept(Cursor cursor) {
        Receipt receipt = new Receipt();
        receipt.setRecieptId(cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.RECIEPT_ID)));
        receipt.setRecieptNumber(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.RECIEPT_NUMBER)));
        receipt.setVehicleId(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.VEHICLE_ID)));
        receipt.setVehicleBrand(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.VEHICLE_BRAND)));
        receipt.setVehicleModel(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.VEHICLE_MODEL)));
        receipt.setPurchaseDate(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.PURCHASE_DATE)));
        receipt.setUnitPrice(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.UNIT_PRICE)));
        receipt.setQuantity(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.QUANTITY)));
        receipt.setTotalPrice(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.TOTAL_PRICE)));

        int notesIndex = cursor.getColumnIndexOrThrow(DatabaseHelper.NOTES);
        receipt.setNotes(cursor.isNull(notesIndex) ? null : cursor.getString(notesIndex));

        return receipt;
    }
}