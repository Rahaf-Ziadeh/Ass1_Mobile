package com.example.ass1_mobile;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TripsAdapter extends RecyclerView.Adapter<TripsAdapter.TripViewHolder> {

    private Context context;
    private List<Trip> trips;

    public TripsAdapter(Context context, List<Trip> trips) {
        this.context = context;
        this.trips = trips;
    }

    @NonNull
    @Override
    public TripViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_trip, parent, false);
        return new TripViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TripViewHolder holder, int position) {
        Trip trip = trips.get(position);

        holder.destination.setText(trip.getDestination());
        holder.date.setText(trip.getDate());
        holder.type.setText(trip.getTripType());

        holder.itemView.setOnClickListener(v -> {
            Intent i = new Intent(context, TripDetailsActivity.class);
            i.putExtra("id", trip.getId());
            context.startActivity(i);
        });

        holder.itemView.setOnLongClickListener(v -> {
            Intent i = new Intent(context, ManageTripActivity.class);
            i.putExtra("id", trip.getId());
            context.startActivity(i);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return trips.size();
    }

    public static class TripViewHolder extends RecyclerView.ViewHolder {
        TextView destination, date, type;

        public TripViewHolder(@NonNull View itemView) {
            super(itemView);
            destination = itemView.findViewById(R.id.txtDestination);
            date = itemView.findViewById(R.id.txtDate);
            type = itemView.findViewById(R.id.txtType);
        }
    }
}
