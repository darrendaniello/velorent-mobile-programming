package com.example.velorent.database.dbhelper;

import android.content.Context;

import com.example.velorent.database.model.Rental;
import com.example.velorent.database.model.User;
import com.example.velorent.database.model.Vehicle;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class JsonHelper {

    public static List<Rental> loadRentals(Context context) {
        Type type = new TypeToken<List<Rental>>() {}.getType();
        return loadList(context, "rentals.json", type);
    }

    public static List<User> loadUsers(Context context) {
        Type type = new TypeToken<List<User>>() {}.getType();
        return loadList(context, "users.json", type);
    }

    public static List<Vehicle> loadVehicles(Context context) {
        Type type = new TypeToken<List<Vehicle>>() {}.getType();
        return loadList(context, "vehicles.json", type);
    }

    // Method umum untuk membaca file JSON dari folder assets
    private static <T> List<T> loadList(Context context, String fileName, Type type) {
        try (InputStream is = context.getAssets().open(fileName);
             InputStreamReader reader = new InputStreamReader(is, StandardCharsets.UTF_8)) {

            List<T> result = new Gson().fromJson(reader, type);
            return result != null ? result : new ArrayList<>();

        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}