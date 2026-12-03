package com.example.smartserve.model;

public class Appointment {
    private String id;
    private String serviceTitle;
    private String sector;
    private String category;
    private String date;
    private String timeSlot;
    private String status;
    private float rating;
    private String reviewText;

    public Appointment(String id, String serviceTitle, String sector, String category,
                       String date, String timeSlot, String status,
                       float rating, String reviewText) {
        this.id = id;
        this.serviceTitle = serviceTitle;
        this.sector = sector;
        this.category = category;
        this.date = date;
        this.timeSlot = timeSlot;
        this.status = status;
        this.rating = rating;
        this.reviewText = reviewText;
    }

    public String getId() { return id; }
    public String getServiceTitle() { return serviceTitle; }
    public String getSector() { return sector; }
    public String getCategory() { return category; }
    public String getDate() { return date; }
    public String getTimeSlot() { return timeSlot; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public float getRating() { return rating; }
    public void setRating(float rating) { this.rating = rating; }
    public String getReviewText() { return reviewText; }
    public void setReviewText(String reviewText) { this.reviewText = reviewText; }
}