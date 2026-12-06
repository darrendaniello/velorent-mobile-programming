package com.example.velorent.database.dbhelper;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DatabaseHelper extends SQLiteOpenHelper {

    public DatabaseHelper(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
        super(context, "velorent.db", factory, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("PRAGMA foreign_key = ON");

        String createTableCart =  "CREATE TABLE IF NOT EXISTS Reciept (" +
                "RecieptID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "RecieptVehicleID INTEGER NOT NULL," +
                "RecieptTimestamp TIME NOT NULL," +
                "RecieptTotal TEXT NOT NULL," +
                "RecieptStatus TEXT NOT NULL," +
                "FOREIGN KEY (RecipetVehicleID) REFERENCES Vehicle(VehicleID))";

        String createTableVehicle = "CREATE TABLE IF NOT EXISTS Vehicle (" +
                "VehicleID INTEGER PRIMARY KEY AUTOINCREMENT," +
                "VehicleModel TEXT NOT NULL," +
                "VehicleType TEXT NOT NULL," +
                "VehicleBrand TEXT NOT NULL," +
                "VehiclePrice INTEGER NOT NULL," +
                "VehicleTransmission TEXT NOT NULL," +
                "VehicleImage TEXT NOT NULL," +
                "VehicleDesc TEXT NOT NULL )";

        db.execSQL(createTableCart);
        db.execSQL(createTableVehicle);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS Reciept");
        db.execSQL("DROP TABLE IF EXISTS Vehicle");
        onCreate(db);
    }
}
