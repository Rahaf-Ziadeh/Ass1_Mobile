package com.example.ass1_mobile;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class TripStorage {

    private static final String PREFS_FILE = "trip_prefs";
    private static final String TRIPS_KEY = "trips_key";

    private static SharedPreferences getPrefs(Context ctx) {
        return ctx.getSharedPreferences(PREFS_FILE, Context.MODE_PRIVATE);
    }

    public static void saveTrips(Context ctx, List<Trip> tripList) {
        Gson gson = new Gson();
        String data = gson.toJson(tripList);
        getPrefs(ctx).edit().putString(TRIPS_KEY, data).apply();
    }

    public static List<Trip> loadTrips(Context ctx) {
        String data = getPrefs(ctx).getString(TRIPS_KEY, null);
        if (data == null || data.isEmpty()) return new ArrayList<>();

        Gson gson = new Gson();
        Type listType = new TypeToken<List<Trip>>() {}.getType();
        return gson.fromJson(data, listType);
    }

    public static void clearAllTrips(Context ctx) {
        getPrefs(ctx).edit().remove(TRIPS_KEY).apply();
    }
}
