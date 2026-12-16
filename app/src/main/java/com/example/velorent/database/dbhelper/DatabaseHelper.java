package com.example.velorent.database.dbhelper;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.velorent.database.model.Vehicle;
import androidx.annotation.Nullable;
import java.util.List;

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
    public static final String RENTAL_VEHICLE_ID = "VehicleID";
    public static final String RENTAL_DURATION = "Duration";
    public static final String RENTAL_START_DATE = "StartDate";
    public static final String RENTAL_STATUS = "Status";

    // Vehicle
    public static final String VEHICLE_ID = "VehicleID";
    public static final String VEHICLE_BRAND = "Brand";
    public static final String VEHICLE_MODEL = "ModelName";
    public static final String VEHICLE_TYPE = "Type";
    public static final String VEHICLE_PRICE_PER_DAY = "PricePerDay";
    public static final String VEHICLE_TRANSMISSION = "Transmission";
    public static final String VEHICLE_IMAGE = "ImageLink";
    public static final String VEHICLE_DESC = "Description";

    private static final String CREATE_TABLE_RENTAL = "CREATE TABLE IF NOT EXISTS " + TABLE_RENTAL + " (" +
            RENTAL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            RENTAL_VEHICLE_ID + " INTEGER NOT NULL, " +
            RENTAL_DURATION + " INTEGER NOT NULL, " +
            RENTAL_START_DATE + " TEXT NOT NULL, " +
            RENTAL_STATUS + " TEXT NOT NULL, " +
            "FOREIGN KEY (" + RENTAL_VEHICLE_ID + ") REFERENCES " + TABLE_VEHICLE + "(" + VEHICLE_ID + ")" +
            ")";
            
    private static final String CREATE_TABLE_VEHICLE = "CREATE TABLE IF NOT EXISTS " + TABLE_VEHICLE + " (" +
            VEHICLE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            VEHICLE_BRAND + " TEXT NOT NULL, " +
            VEHICLE_MODEL + " TEXT NOT NULL, " +
            VEHICLE_TYPE + " TEXT NOT NULL, " +
            VEHICLE_PRICE_PER_DAY + " INTEGER NOT NULL, " +
            VEHICLE_TRANSMISSION + " TEXT NOT NULL, " +
            VEHICLE_IMAGE + " TEXT NOT NULL, " +
            VEHICLE_DESC + " TEXT NOT NULL" +
            ")";

    private static DatabaseHelper instance;
    private final Context appContext;

    public static synchronized DatabaseHelper getInstance(Context context) {
        if (instance == null) {
            instance = new DatabaseHelper(context.getApplicationContext());
        }
        return instance;
    }

    public DatabaseHelper(Context context){
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
        this.appContext = context.getApplicationContext();
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("PRAGMA foreign_key = ON;");

        db.execSQL(CREATE_TABLE_RENTAL);
        db.execSQL(CREATE_TABLE_VEHICLE);
        
        seedVehicles(db);
    }

    private void seedVehicles(SQLiteDatabase db) {
        List<Vehicle> vehicles = JsonHelper.loadVehicles(appContext);
        for (Vehicle vehicle : vehicles) {
            ContentValues values = new ContentValues();
            values.put(VEHICLE_ID, vehicle.getVehicleId());
            values.put(VEHICLE_BRAND, vehicle.getBrand());
            values.put(VEHICLE_MODEL, vehicle.getModelName());
            values.put(VEHICLE_TYPE, vehicle.getType());
            values.put(VEHICLE_PRICE_PER_DAY, vehicle.getPricePerDay());
            values.put(VEHICLE_TRANSMISSION, vehicle.getTransmission());
            values.put(VEHICLE_IMAGE, vehicle.getImage());
            values.put(VEHICLE_DESC, vehicle.getDescription());
            db.insert(TABLE_VEHICLE, null, values);
        }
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
