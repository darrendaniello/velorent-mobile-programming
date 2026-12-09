package com.example.velorent.database.dbhelper;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "velorant_reciepts.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_RECIEPT = "Reciept";

    public static final String RECIEPT_ID = "RecieptID";
    public static final String RECIEPT_NUMBER = "RecieptNumber";
    public static final String VEHICLE_ID = "VehicleID";
    public static final String VEHICLE_BRAND = "Brand";
    public static final String VEHICLE_MODEL = "Model";
    public static final String PURCHASE_DATE = "Date";
    public static final String UNIT_PRICE = "UnitPrice";
    public static final String QUANTITY = "Qty";
    public static final String TOTAL_PRICE = "TotalPrice";
    public static final String NOTES = "Note";

    private static final String CREATE_TABLE_RECIEPT = "CREATE TABLE IF NOT EXISTS " + TABLE_RECIEPT + " (" +
            RECIEPT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            RECIEPT_NUMBER + " TEXT NOT NULL UNIQUE, " +
            VEHICLE_ID + " TEXT NOT NULL, " +
            VEHICLE_BRAND + " TEXT NOT NULL, " +
            VEHICLE_MODEL + " TEXT NOT NULL, " +
            PURCHASE_DATE + " TEXT NOT NULL, " +
            UNIT_PRICE + " INTEGER NOT NULL, " +
            QUANTITY + " INTEGER NOT NULL DEFAULT 1, " +
            TOTAL_PRICE + " INTEGER NOT NULL, " +
            NOTES + " TEXT" +
            ") ";

    public DatabaseHelper(Context context){
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_RECIEPT);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RECIEPT);
        onCreate(db
        );
    }
}
