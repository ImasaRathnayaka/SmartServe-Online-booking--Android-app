package com.example.smartserve;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.smartserve.model.Appointment;

import java.util.ArrayList;
import java.util.List;

public class BookingsActivity extends AppCompatActivity {

    private RecyclerView rvBookings;
    private TextView tvEmptyBookings;
    private BookingStorage storage;
    private List<Appointment> appointmentList = new ArrayList<>();
    private BookingAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bookings);

        rvBookings = findViewById(R.id.rvBookings);
        tvEmptyBookings = findViewById(R.id.tvEmptyBookings);
        rvBookings.setLayoutManager(new LinearLayoutManager(this));

        storage = new BookingStorage(this);
        List<Appointment> loaded = storage.getAppointments();
        appointmentList = (loaded != null) ? loaded : new ArrayList<>();

        adapter = new BookingAdapter(appointmentList, new BookingAdapter.OnBookingActionListener() {
            @Override
            public void onSaveReview(int position, Appointment appointment, float rating, String reviewText) {
                if (position < 0 || position >= appointmentList.size()) return;
                appointment.setRating(rating);
                appointment.setReviewText(reviewText);
                storage.saveAppointments(appointmentList);
                adapter.notifyItemChanged(position);
                Toast.makeText(BookingsActivity.this, "Review saved", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onCancelBooking(int position, Appointment appointment) {
                if (position < 0 || position >= appointmentList.size()) return;
                appointment.setStatus("Cancelled");
                storage.saveAppointments(appointmentList);
                adapter.notifyItemChanged(position);
                Toast.makeText(BookingsActivity.this, "Booking cancelled", Toast.LENGTH_SHORT).show();
            }
        });

        rvBookings.setAdapter(adapter);
        updateEmptyView();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateEmptyView();
    }

    private void updateEmptyView() {
        if (appointmentList == null || appointmentList.isEmpty()) {
            tvEmptyBookings.setVisibility(View.VISIBLE);
            rvBookings.setVisibility(View.GONE);
        } else {
            tvEmptyBookings.setVisibility(View.GONE);
            rvBookings.setVisibility(View.VISIBLE);
        }
    }
}