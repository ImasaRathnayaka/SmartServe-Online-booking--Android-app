package com.example.smartserve;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.smartserve.model.Appointment;

import java.util.Calendar;
import java.util.Locale;
import java.util.UUID;

public class BookingActivity extends AppCompatActivity {

    private TextView tvSelectedDate;
    private TextView[] dateCards;
    private String[] cardDates;
    private TextView[] slotViews;

    private String selectedDate = "";
    private String selectedSlot = "";
    private String serviceTitle, serviceSector, serviceCategory, serviceLocation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        serviceTitle = getIntent().getStringExtra("service_title");
        serviceSector = getIntent().getStringExtra("service_sector");
        serviceCategory = getIntent().getStringExtra("service_category");
        serviceLocation = getIntent().getStringExtra("service_location");

        if (serviceTitle == null || serviceTitle.isEmpty()) serviceTitle = "Book Service";
        if (serviceSector == null) serviceSector = "Government";
        if (serviceCategory == null) serviceCategory = "General";
        if (serviceLocation == null) serviceLocation = "";

        ImageView ivServiceThumb = findViewById(R.id.ivServiceThumb);
        TextView btnBack = findViewById(R.id.btnBackBooking);
        TextView tvTitle = findViewById(R.id.tvBookingServiceTitle);
        TextView tvSectorCat = findViewById(R.id.tvBookingSectorCat);
        TextView tvLocation = findViewById(R.id.tvBookingLocation);
        TextView btnPickDate = findViewById(R.id.btnPickDate);
        tvSelectedDate = findViewById(R.id.tvSelectedDate);
        Button btnConfirm = findViewById(R.id.btnConfirmBooking);

        tvTitle.setText(serviceTitle);
        tvSectorCat.setText(serviceSector + " • " + serviceCategory);
        tvLocation.setText("📍 Location: " + serviceLocation);
        updateServiceThumbnail(ivServiceThumb);

        btnBack.setOnClickListener(v -> finish());

        setupQuickDateCards();
        btnPickDate.setOnClickListener(v -> showDatePicker());
        setupTimeSlots();

        btnConfirm.setOnClickListener(v -> {
            if (selectedDate.isEmpty()) {
                Toast.makeText(this, "Please select a date first", Toast.LENGTH_SHORT).show();
                return;
            }
            if (selectedSlot.isEmpty()) {
                Toast.makeText(this, "Please select a time slot", Toast.LENGTH_SHORT).show();
                return;
            }

            Appointment appointment = new Appointment(
                    UUID.randomUUID().toString(),
                    serviceTitle,
                    serviceSector,
                    serviceCategory,
                    selectedDate,
                    selectedSlot,
                    "Confirmed",
                    0f,
                    ""
            );

            new BookingStorage(this).addAppointment(appointment);
            Toast.makeText(this, "Appointment Confirmed for " + selectedDate + " (" + selectedSlot + ")",
                    Toast.LENGTH_LONG).show();
            finish();
        });
    }

    private void updateServiceThumbnail(ImageView ivServiceThumb) {
        if (ivServiceThumb == null) return;

        String combined = ((serviceTitle != null ? serviceTitle : "") + " " +
                (serviceSector != null ? serviceSector : "") + " " +
                (serviceCategory != null ? serviceCategory : "")).toLowerCase(Locale.ROOT);

        if (combined.contains("hospital") || combined.contains("clinic")
                || combined.contains("doctor") || combined.contains("health")
                || combined.contains("medical") || combined.contains("ayurvedic")) {
            ivServiceThumb.setImageResource(R.drawable.provider_doctor);
        } else if (combined.contains("government") || combined.contains("gov")
                || combined.contains("office") || combined.contains("department")
                || combined.contains("ministry") || combined.contains("divisional")
                || combined.contains("grama")) {
            ivServiceThumb.setImageResource(R.drawable.provider_office);
        } else {
            ivServiceThumb.setImageResource(R.drawable.provider_service);
        }
    }

    private void setupQuickDateCards() {
        dateCards = new TextView[]{
                findViewById(R.id.dateCard1),
                findViewById(R.id.dateCard2),
                findViewById(R.id.dateCard3),
                findViewById(R.id.dateCard4)
        };
        cardDates = new String[dateCards.length];

        Calendar baseCal = Calendar.getInstance();
        for (int i = 0; i < dateCards.length; i++) {
            Calendar itemCal = (Calendar) baseCal.clone();
            itemCal.add(Calendar.DAY_OF_MONTH, i);

            String dayShort = itemCal.getDisplayName(Calendar.DAY_OF_WEEK, Calendar.SHORT, Locale.getDefault());
            int dayNum = itemCal.get(Calendar.DAY_OF_MONTH);
            String formattedDate = String.format(Locale.getDefault(),
                    "%04d-%02d-%02d",
                    itemCal.get(Calendar.YEAR),
                    itemCal.get(Calendar.MONTH) + 1,
                    dayNum);

            cardDates[i] = formattedDate;
            dateCards[i].setText(dayShort + "\n" + dayNum);

            final int idx = i;
            dateCards[i].setOnClickListener(v -> {
                selectedDate = cardDates[idx];
                tvSelectedDate.setText("📅 Date: " + selectedDate);
                highlightDateCard(dateCards[idx]);
            });
        }
    }

    private void highlightDateCard(TextView activeCard) {
        int white = getColor(R.color.ss_white);
        int primary = getColor(R.color.ss_text_primary);

        for (TextView card : dateCards) {
            if (card == activeCard) {
                card.setBackgroundResource(R.drawable.bg_date_selected);
                card.setTextColor(white);
            } else {
                card.setBackgroundResource(R.drawable.bg_date_unselected);
                card.setTextColor(primary);
            }
        }
    }

    private void clearDateCardHighlight() {
        int primary = getColor(R.color.ss_text_primary);
        for (TextView card : dateCards) {
            card.setBackgroundResource(R.drawable.bg_date_unselected);
            card.setTextColor(primary);
        }
    }

    private void setupTimeSlots() {
        slotViews = new TextView[]{
                findViewById(R.id.slot0800), findViewById(R.id.slot0830), findViewById(R.id.slot0900),
                findViewById(R.id.slot0930), findViewById(R.id.slot1000), findViewById(R.id.slot1030),
                findViewById(R.id.slot1100), findViewById(R.id.slot1130), findViewById(R.id.slot1200),
                findViewById(R.id.slot1230), findViewById(R.id.slot0100), findViewById(R.id.slot0130),
                findViewById(R.id.slot0200), findViewById(R.id.slot0230), findViewById(R.id.slot0300)
        };

        for (TextView slot : slotViews) {
            slot.setOnClickListener(v -> {
                selectedSlot = slot.getText().toString();
                highlightSlot(slot);
            });
        }
    }

    private void highlightSlot(TextView activeSlot) {
        int white = getColor(R.color.ss_white);
        int primary = getColor(R.color.ss_text_primary);

        for (TextView slot : slotViews) {
            if (slot == activeSlot) {
                slot.setBackgroundResource(R.drawable.bg_slot_selected);
                slot.setTextColor(white);
            } else {
                slot.setBackgroundResource(R.drawable.bg_slot_unselected);
                slot.setTextColor(primary);
            }
        }
    }

    private void showDatePicker() {
        Calendar cal = Calendar.getInstance();
        DatePickerDialog dialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    selectedDate = String.format(Locale.getDefault(),
                            "%04d-%02d-%02d", year, month + 1, dayOfMonth);
                    tvSelectedDate.setText("📅 Date: " + selectedDate);
                    clearDateCardHighlight();
                },
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
        );
        dialog.show();
    }
}