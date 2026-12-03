package com.example.smartserve;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.smartserve.model.ServiceItem;
import com.example.smartserve.model.SessionManager;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private Spinner spSector, spCategory;
    private EditText etSearchService;
    private ServiceAdapter adapter;
    private List<ServiceItem> allServices;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        SessionManager sessionManager = new SessionManager(this);
        TextView tvWelcomeUser = findViewById(R.id.tvWelcomeUser);
        TextView tvUserRole = findViewById(R.id.tvUserRole);
        tvWelcomeUser.setText("Welcome, " + sessionManager.getUserName());
        tvUserRole.setText("Role: " + sessionManager.getUserRole());

        Button btnMyBookings = findViewById(R.id.btnMyBookings);
        btnMyBookings.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, BookingsActivity.class);
            startActivity(intent);
        });

        etSearchService = findViewById(R.id.etSearchService);
        spSector = findViewById(R.id.spSector);
        spCategory = findViewById(R.id.spCategory);
        RecyclerView rvServices = findViewById(R.id.rvServices);

        String[] sectors = {"All", "Government", "Private"};
        ArrayAdapter<String> sectorAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, sectors);
        sectorAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spSector.setAdapter(sectorAdapter);

        String[] categories = {
                "All", "Divisional Secretariat", "Government Hospital",
                "Passport", "Grama Niladhari", "Private Hospital / Clinic",
                "Salon", "Education & Tuition", "Electrical"
        };
        ArrayAdapter<String> categoryAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, categories);
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCategory.setAdapter(categoryAdapter);

        allServices = SampleServices.getAllServices();
        adapter = new ServiceAdapter(new ArrayList<>(allServices), item -> {
            Intent intent = new Intent(MainActivity.this, BookingActivity.class);
            intent.putExtra("service_title", item.getTitle());
            intent.putExtra("service_sector", item.getSector());
            intent.putExtra("service_category", item.getCategory());
            intent.putExtra("service_location", item.getLocation());
            intent.putStringArrayListExtra("time_slots", new ArrayList<>(item.getTimeSlots()));
            startActivity(intent);
        });

        rvServices.setLayoutManager(new GridLayoutManager(this, 2));
        rvServices.setAdapter(adapter);

        AdapterView.OnItemSelectedListener filterListener = new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                filterServices();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        };

        spSector.setOnItemSelectedListener(filterListener);
        spCategory.setOnItemSelectedListener(filterListener);

        etSearchService.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterServices();
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });
    }

    private void filterServices() {
        String selectedSector = spSector.getSelectedItem() != null
                ? spSector.getSelectedItem().toString() : "All";
        String selectedCategory = spCategory.getSelectedItem() != null
                ? spCategory.getSelectedItem().toString() : "All";
        String query = etSearchService.getText().toString().trim().toLowerCase();

        List<ServiceItem> filtered = new ArrayList<>();
        for (ServiceItem item : allServices) {
            boolean matchesSector = selectedSector.equals("All")
                    || item.getSector().equalsIgnoreCase(selectedSector);
            boolean matchesCategory = selectedCategory.equals("All")
                    || item.getCategory().equalsIgnoreCase(selectedCategory);
            boolean matchesQuery = query.isEmpty()
                    || item.getTitle().toLowerCase().contains(query)
                    || item.getCategory().toLowerCase().contains(query)
                    || item.getSector().toLowerCase().contains(query);

            if (matchesSector && matchesCategory && matchesQuery) {
                filtered.add(item);
            }
        }
        adapter.updateList(filtered);
    }
}