package com.easycampus.model;

/**
 * Model class representing a campus event.
 */
public class Event {
    private int id;
    private String title;
    private String category;
    private String venue;
    private int seats;

    public Event(int id, String title, String category, String venue, int seats) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.venue = venue;
        this.seats = seats;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public String getVenue() { return venue; }
    public int getSeats() { return seats; }
}
