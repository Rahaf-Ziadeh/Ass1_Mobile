package com.example.ass1_mobile;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SearchView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    TripsAdapter adapter;
    Button btnAddTrip, btnClearTrips;
    TextView txtNoTrips;
    SearchView searchView;

    List<Trip> allTrips;
    List<Trip> filteredTrips;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerTrips);
        btnAddTrip = findViewById(R.id.btnAddTrip);
        btnClearTrips = findViewById(R.id.btnClearTrips);
        txtNoTrips = findViewById(R.id.txtNoTrips);
        searchView = findViewById(R.id.searchView);

        btnAddTrip.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, ManageTripActivity.class);
            startActivity(i);
        });

        btnClearTrips.setOnClickListener(v -> {
            TripStorage.clearAll(this);
            searchView.setQuery("", false);
            loadData();
        });

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) { return false; }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterTrips(newText);
                return true;
            }
        });

        loadData();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    private void loadData() {
        allTrips = TripStorage.loadTrips(this);
        filteredTrips = new ArrayList<>(allTrips);

        if (allTrips.isEmpty()) {
            recyclerView.setVisibility(View.GONE);
            txtNoTrips.setText("No trips yet");
            txtNoTrips.setVisibility(View.VISIBLE);
            btnAddTrip.setVisibility(View.VISIBLE);
            btnClearTrips.setVisibility(View.GONE);
            searchView.setVisibility(View.GONE);
        } else {
            txtNoTrips.setVisibility(View.GONE);
            btnAddTrip.setVisibility(View.VISIBLE);
            btnClearTrips.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.VISIBLE);
            searchView.setVisibility(View.VISIBLE);

            adapter = new TripsAdapter(this, filteredTrips);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(adapter);
        }
    }

    private void filterTrips(String text) {
        if (filteredTrips == null || allTrips == null || adapter == null) return;

        filteredTrips.clear();

        if (text == null || text.trim().isEmpty()) {
            filteredTrips.addAll(allTrips);
        } else {
            String q = text.toLowerCase();
            for (Trip t : allTrips) {
                if (t.getDestination().toLowerCase().contains(q)
                        || t.getTripType().toLowerCase().contains(q)
                        || t.getDate().toLowerCase().contains(q)) {
                    filteredTrips.add(t);
                }
            }
        }

        adapter.notifyDataSetChanged();

        if (filteredTrips.isEmpty()) {
            recyclerView.setVisibility(View.GONE);
            txtNoTrips.setText("No trips found");
            txtNoTrips.setVisibility(View.VISIBLE);
        } else {
            txtNoTrips.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
        }
    }
}
