package com.example.ass1_mobile;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class DetailsActivity extends AppCompatActivity {

    private TextView destTxt, typeTxt, dateTxt, notesTxt;
    private ImageView destImg;
    private Button editBtn;

    private Trip currentTrip;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trip_details);

        bindViews();
        loadTripAndShow();
        setupEdit();
    }

    private void bindViews() {
        destTxt = findViewById(R.id.txtDestination);
        dateTxt = findViewById(R.id.txtDate);
        typeTxt = findViewById(R.id.txtType);
        notesTxt = findViewById(R.id.txtNotes);
        destImg = findViewById(R.id.imgDestination);
        editBtn = findViewById(R.id.btnEdit);
    }

    private void loadTripAndShow() {
        int id = getIntent().getIntExtra("id", -1);
        List<Trip> trips = TripStorage.loadTrips(this);

        for (Trip t : trips) {
            if (t.getId() == id) {
                currentTrip = t;
                break;
            }
        }

        if (currentTrip == null) return;

        destTxt.setText(currentTrip.getDestination());
        dateTxt.setText(currentTrip.getDate());
        typeTxt.setText(currentTrip.getTripType());
        notesTxt.setText(currentTrip.getNotes());

        String imgName = currentTrip.getDestination().toLowerCase().replace(" ", "_");
        int imgRes = getResources().getIdentifier(imgName, "drawable", getPackageName());
        destImg.setImageResource(imgRes != 0 ? imgRes : R.drawable.ic_launcher_foreground);
    }

    private void setupEdit() {
        editBtn.setOnClickListener(v -> {
            if (currentTrip == null) return;
            Intent i = new Intent(DetailsActivity.this, ManageTripActivity.class);
            i.putExtra("id", currentTrip.getId());
            startActivity(i);
        });
    }
}
