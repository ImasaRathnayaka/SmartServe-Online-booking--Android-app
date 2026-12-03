package com.example.smartserve;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.smartserve.model.Appointment;

import java.util.List;
import java.util.Locale;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.BookingViewHolder> {

    public interface OnBookingActionListener {
        void onSaveReview(int position, Appointment appointment, float rating, String reviewText);
        void onCancelBooking(int position, Appointment appointment);
    }

    private final List<Appointment> appointments;
    private final OnBookingActionListener listener;

    public BookingAdapter(List<Appointment> appointments, OnBookingActionListener listener) {
        this.appointments = appointments;
        this.listener = listener;
    }

    @NonNull
    @Override
    public BookingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_booking, parent, false);
        return new BookingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookingViewHolder holder, int position) {
        Appointment item = appointments.get(position);

        holder.tvBookingTitle.setText(item.getServiceTitle());
        holder.tvBookingDetails.setText("📅 " + item.getDate() + " • 🕒 " + item.getTimeSlot());
        holder.tvBookingStatus.setText("Status: " + item.getStatus());
        updateBookingThumbnail(holder.ivBookingThumb, item);

        if ("Cancelled".equalsIgnoreCase(item.getStatus())) {
            holder.tvBookingStatus.setTextColor(
                    holder.itemView.getContext().getColor(R.color.ss_danger));
            holder.btnCancelBooking.setEnabled(false);
            holder.btnCancelBooking.setAlpha(0.5f);
        } else {
            holder.tvBookingStatus.setTextColor(
                    holder.itemView.getContext().getColor(R.color.ss_color_booking));
            holder.btnCancelBooking.setEnabled(true);
            holder.btnCancelBooking.setAlpha(1.0f);
        }

        holder.ratingBarService.setRating(item.getRating());
        holder.etReviewComment.setText(item.getReviewText());

        holder.btnSaveReview.setOnClickListener(v -> {
            int pos = holder.getBindingAdapterPosition();
            if (pos == RecyclerView.NO_POSITION || listener == null) return;
            Appointment currentItem = appointments.get(pos);
            float rating = holder.ratingBarService.getRating();
            String review = holder.etReviewComment.getText().toString().trim();
            listener.onSaveReview(pos, currentItem, rating, review);
        });

        holder.btnCancelBooking.setOnClickListener(v -> {
            int pos = holder.getBindingAdapterPosition();
            if (pos == RecyclerView.NO_POSITION || listener == null) return;
            Appointment currentItem = appointments.get(pos);
            listener.onCancelBooking(pos, currentItem);
        });
    }

    private void updateBookingThumbnail(ImageView ivThumb, Appointment item) {
        if (ivThumb == null || item == null) return;

        String title = item.getServiceTitle() != null ? item.getServiceTitle() : "";
        String combined = title.toLowerCase(Locale.ROOT);

        if (combined.contains("hospital") || combined.contains("clinic")
                || combined.contains("doctor") || combined.contains("health")
                || combined.contains("medical") || combined.contains("ayurvedic")) {
            ivThumb.setImageResource(R.drawable.booking_health);
        } else if (combined.contains("government") || combined.contains("gov")
                || combined.contains("office") || combined.contains("department")
                || combined.contains("ministry") || combined.contains("divisional")
                || combined.contains("grama") || combined.contains("passport")) {
            ivThumb.setImageResource(R.drawable.booking_gov);
        } else {
            ivThumb.setImageResource(R.drawable.booking_general);
        }
    }

    @Override
    public int getItemCount() {
        return appointments == null ? 0 : appointments.size();
    }

    static class BookingViewHolder extends RecyclerView.ViewHolder {
        ImageView ivBookingThumb;
        TextView tvBookingTitle, tvBookingDetails, tvBookingStatus;
        RatingBar ratingBarService;
        EditText etReviewComment;
        Button btnSaveReview, btnCancelBooking;

        BookingViewHolder(@NonNull View itemView) {
            super(itemView);
            ivBookingThumb = itemView.findViewById(R.id.ivBookingThumb);
            tvBookingTitle = itemView.findViewById(R.id.tvBookingTitle);
            tvBookingDetails = itemView.findViewById(R.id.tvBookingDetails);
            tvBookingStatus = itemView.findViewById(R.id.tvBookingStatus);
            ratingBarService = itemView.findViewById(R.id.ratingBarService);
            etReviewComment = itemView.findViewById(R.id.etReviewComment);
            btnSaveReview = itemView.findViewById(R.id.btnSaveReview);
            btnCancelBooking = itemView.findViewById(R.id.btnCancelBooking);
        }
    }
}