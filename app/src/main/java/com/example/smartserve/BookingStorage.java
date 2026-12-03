package com.example.smartserve;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.smartserve.model.Appointment;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class BookingStorage {

    private static final String PREF_NAME = "SmartServeBookings";
    private static final String KEY_BOOKINGS = "bookings_json";

    private final SharedPreferences prefs;

    public BookingStorage(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void addAppointment(Appointment appointment) {
        List<Appointment> list = getAppointments();
        list.add(0, appointment);
        saveAppointments(list);
    }

    public void saveAppointments(List<Appointment> list) {
        JSONArray array = new JSONArray();
        for (Appointment a : list) {
            try {
                JSONObject obj = new JSONObject();
                obj.put("id", a.getId());
                obj.put("serviceTitle", a.getServiceTitle());
                obj.put("sector", a.getSector());
                obj.put("category", a.getCategory());
                obj.put("date", a.getDate());
                obj.put("timeSlot", a.getTimeSlot());
                obj.put("status", a.getStatus());
                obj.put("rating", a.getRating());
                obj.put("reviewText", a.getReviewText());
                array.put(obj);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        prefs.edit().putString(KEY_BOOKINGS, array.toString()).apply();
    }

    public List<Appointment> getAppointments() {
        List<Appointment> list = new ArrayList<>();
        String raw = prefs.getString(KEY_BOOKINGS, "[]");
        try {
            JSONArray array = new JSONArray(raw);
            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                Appointment a = new Appointment(
                        obj.optString("id", ""),
                        obj.optString("serviceTitle", ""),
                        obj.optString("sector", ""),
                        obj.optString("category", ""),
                        obj.optString("date", ""),
                        obj.optString("timeSlot", ""),
                        obj.optString("status", "Confirmed"),
                        (float) obj.optDouble("rating", 0.0),
                        obj.optString("reviewText", "")
                );
                list.add(a);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return list;
    }
}