package com.example.ass1_mobile;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;

import java.util.Calendar;
import java.util.List;

public class ManageTripActivity extends AppCompatActivity {

    EditText edtDate, edtNotes;
    Spinner spinnerDestination;
    RadioGroup radioGroup;

    Button btnSave;

    int tripId = -1;

    String[] countries = {
            "Palestine", "Jordan", "Egypt", "UAE", "Saudi Arabia",
            "Qatar", "Turkey", "Germany", "USA", "France"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_trip);

        edtDate = findViewById(R.id.edtDate);
        edtNotes = findViewById(R.id.edtNotes);
        spinnerDestination = findViewById(R.id.spinnerDestination);
        radioGroup = findViewById(R.id.radioGroupType);
        btnSave = findViewById(R.id.btnSave);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item, countries
        );
        spinnerDestination.setAdapter(adapter);

        edtDate.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            int year = cal.get(Calendar.YEAR);
            int month = cal.get(Calendar.MONTH);
            int day = cal.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog dialog = new DatePickerDialog(
                    ManageTripActivity.this,
                    (view, y, m, d) -> edtDate.setText(d + "/" + (m + 1) + "/" + y),
                    year, month, day
            );

            dialog.getDatePicker().setMinDate(System.currentTimeMillis() - 1000);
            dialog.show();
        });

        tripId = getIntent().getIntExtra("id", -1);
        List<Trip> trips = TripStorage.loadTrips(this);

        if (tripId != -1) {
            for (Trip t : trips) {
                if (t.getId() == tripId) {

                    edtDate.setText(t.getDate());
                    edtNotes.setText(t.getNotes());


                    int pos = adapter.getPosition(t.getDestination());
                    spinnerDestination.setSelection(pos);

                    switch (t.getTripType()) {
                        case "Solo":
                            radioGroup.check(R.id.radioSolo);
                            break;
                        case "Family":
                            radioGroup.check(R.id.radioFamily);
                            break;
                        case "Friends":
                            radioGroup.check(R.id.radioFriends);
                            break;
                        case "Business":
                            radioGroup.check(R.id.radioBusiness);
                            break;
                    }
                }
            }
        }

        btnSave.setOnClickListener(v -> {

            String date = edtDate.getText().toString().trim();
            String notes = edtNotes.getText().toString().trim();

            String destination = spinnerDestination.getSelectedItem().toString();


            int selectedId = radioGroup.getCheckedRadioButtonId();
            if (selectedId == -1) {
                radioGroup.check(R.id.radioSolo);
                selectedId = R.id.radioSolo;
            }
            RadioButton selectedButton = findViewById(selectedId);
            String type = selectedButton.getText().toString();

            if (tripId == -1) {
                int newId = 1;
                for (Trip t : trips) {
                    if (t.getId() >= newId) newId = t.getId() + 1;
                }
                trips.add(new Trip(
                        newId,
                        destination, date, type, notes
                ));
            } else {
                for (Trip t : trips) {
                    if (t.getId() == tripId) {
                        t.setDestination(destination);
                        t.setDate(date);
                        t.setTripType(type);
                        t.setNotes(notes);
                    }
                }
            }

            TripStorage.saveTrips(this, trips);

            Intent i = new Intent(ManageTripActivity.this, MainActivity.class);
            i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(i);
            finish();
        });
    }
}
