package com.example.velorent.database.dbhelper;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DatabaseHelper extends SQLiteOpenHelper {

    // database
    private static final String DATABASE_NAME = "velorant_reciepts.db";
    private static final int DATABASE_VERSION = 1;

    // table names
    public static final String TABLE_RENTAL = "Rental";
    public static final String TABLE_VEHICLE = "Vehicle";
    public static final String TABLE_USER = "User";

    // rental
    public static final String RENTAL_ID = "RentalID";
    public static final String RENTAL_USER_ID = "UserID";
    public static final String RENTAL_VEHICLE_ID = "VehicleID";
    public static final String RENTAL_DURATION = "Duration";
    public static final String RENTAL_START_DATE = "StartDate";
    public static final String RENTAL_STATUS = "Status";

    // Vehicle
    public static final String VEHICLE_ID = "VehicleID";
    public static final String VEHICLE_BRAND = "Brand";
    public static final String VEHICLE_MODEL = "Model";
    public static final String VEHICLE_PRICE_PER_DAY = "Price/Day";
    public static final String VEHICLE_TRANSMISSION = "Transmission";
    public static final String VEHICLE_IMAGE = "Image Link";
    public static final String VEHICLE_DESC = "Description";

    // User
    public static final String USER_ID = "UserID";
    public static final String USER_NAME = "Username";
    public static final String USER_PASSWORD = "Password";
    public static final String USER_PHONE = "Number";

    private static final String CREATE_TABLE_RENTAL = "CREATE TABLE IF NOT EXISTS " + TABLE_RENTAL + " (" +
            RENTAL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            RENTAL_USER_ID + " INTEGER NOT NULL, " +
            RENTAL_VEHICLE_ID + " INTEGER NOT NULL, " +
            RENTAL_DURATION + " INTEGER NOT NULL, " +
            RENTAL_START_DATE + " TEXT NOT NULL, " +
            RENTAL_STATUS + " TEXT NOT NULL, " +
            "FOREIGN KEY " + RENTAL_USER_ID + " REFERENCES " + TABLE_USER + "(" + USER_ID + ")," +
            "FOREIGN KEY " + RENTAL_VEHICLE_ID + " REFERENCES " + TABLE_VEHICLE + "(" + VEHICLE_ID + ")," +
            ")";

    private static final String CREATE_TABLE_VEHICLE = "CREATE TABLE IF NOT EXISTS " + TABLE_VEHICLE + " (" +
            VEHICLE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            VEHICLE_BRAND + " TEXT NOT NULL, " +
            VEHICLE_MODEL + " TEXT NOT NULL, " +
            VEHICLE_PRICE_PER_DAY + " INTEGER NOT NULL, " +
            VEHICLE_TRANSMISSION + " TEXT NOT NULL, " +
            VEHICLE_IMAGE + " TEXT NOT NULL, " +
            VEHICLE_DESC + "TEXT NOT NULL" +
            ")";

    private static final String CREATE_TABLE_USER = "CREATE TABLE IF NOT EXISTS " +TABLE_USER + " (" +
            USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            USER_NAME + " TEXT NOT NULL, " +
            USER_PASSWORD + " TEXT NOT NULL, " +
            USER_PHONE + " TEXT NOT NULL" +
            ")";


    public DatabaseHelper(Context context){
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("PRAGMA foreign_key = ON;");

        db.execSQL(CREATE_TABLE_RENTAL);
        db.execSQL(CREATE_TABLE_VEHICLE);
        db.execSQL(CREATE_TABLE_USER);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RENTAL);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_VEHICLE);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USER);
        onCreate(db);
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }
}
