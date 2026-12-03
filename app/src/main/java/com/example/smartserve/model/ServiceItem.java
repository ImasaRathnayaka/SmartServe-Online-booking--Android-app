package com.example.smartserve.model;

import java.util.List;

public class ServiceItem {
    private String id;
    private String title;
    private String sector;
    private String category;
    private String location;
    private String feeInfo;
    private List<String> timeSlots;

    public ServiceItem(String id, String title, String sector, String category,
                       String location, String feeInfo, List<String> timeSlots) {
        this.id = id;
        this.title = title;
        this.sector = sector;
        this.category = category;
        this.location = location;
        this.feeInfo = feeInfo;
        this.timeSlots = timeSlots;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getSector() { return sector; }
    public String getCategory() { return category; }
    public String getLocation() { return location; }
    public String getFeeInfo() { return feeInfo; }
    public List<String> getTimeSlots() { return timeSlots; }
}