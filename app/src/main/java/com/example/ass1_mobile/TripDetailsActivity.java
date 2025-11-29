package com.example.ass1_mobile;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class TripDetailsActivity extends AppCompatActivity {

    TextView txtDestination, txtType, txtDate, txtNotes;
    ImageView imgDestination;
    Button btnEdit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trip_details);

        txtDestination = findViewById(R.id.txtDestination);
        txtDate = findViewById(R.id.txtDate);
        txtType = findViewById(R.id.txtType);
        txtNotes = findViewById(R.id.txtNotes);
        imgDestination = findViewById(R.id.imgDestination);
        btnEdit = findViewById(R.id.btnEdit);

        int id = getIntent().getIntExtra("id", -1);
        List<Trip> trips = TripStorage.loadTrips(this);

        Trip selectedTrip = null;

        for (Trip t : trips) {
            if (t.getId() == id) {
                selectedTrip = t;

                txtDestination.setText(t.getDestination());
                txtDate.setText(t.getDate());
                txtType.setText(t.getTripType());
                txtNotes.setText(t.getNotes());

                String imageName = t.getDestination().toLowerCase().replace(" ", "_");
                int imgId = getResources().getIdentifier(imageName, "drawable", getPackageName());
                imgDestination.setImageResource(imgId != 0 ? imgId : R.drawable.ic_launcher_foreground);
            }
        }

        Trip finalTrip = selectedTrip;
        btnEdit.setOnClickListener(v -> {
            if (finalTrip != null) {
                Intent i = new Intent(TripDetailsActivity.this, ManageTripActivity.class);
                i.putExtra("id", finalTrip.getId());
                startActivity(i);
            }
        });
    }
}
