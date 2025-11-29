package com.example.ass1_mobile;

public class Trip {
    private int id;
    private String destination;
    private String date;
    private String tripType;

    private String notes;

    public Trip(int id, String destination, String date,
                String tripType, String notes) {
        this.id = id;
        this.destination = destination;
        this.date = date;
        this.tripType = tripType;
        this.notes = notes;
    }

    public int getId() { return id; }
    public String getDestination() { return destination; }
    public String getDate() { return date; }
    public String getTripType() { return tripType; }
    public String getNotes() { return notes; }

    public void setDestination(String destination) { this.destination = destination; }
    public void setDate(String date) { this.date = date; }
    public void setTripType(String tripType) { this.tripType = tripType; }

    public void setNotes(String notes) { this.notes = notes; }
}
