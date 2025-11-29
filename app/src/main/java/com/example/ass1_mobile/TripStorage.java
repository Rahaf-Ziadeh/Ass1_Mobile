package com.example.ass1_mobile;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.util.ArrayList;
import java.util.List;

public class TripStorage {

    private static final String PREF_NAME = "trip_prefs";
    private static final String KEY_TRIPS = "trips";

    public static void saveTrips(Context context, List<Trip> trips) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        Gson gson = new Gson();
        editor.putString(KEY_TRIPS, gson.toJson(trips));
        editor.apply();
    }

    public static List<Trip> loadTrips(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String json = prefs.getString(KEY_TRIPS, null);
        if (json == null) return new ArrayList<>();
        Gson gson = new Gson();
        return gson.fromJson(json, new TypeToken<List<Trip>>(){}.getType());
    }

    public static void clearAll(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        prefs.edit().clear().apply();
    }
}
