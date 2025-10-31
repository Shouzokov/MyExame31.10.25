package com.example.myexame;

public class Place {
    String title;
    String description;
    String imageUrl;
    double latitude;
    double longitude;

    public Place(String title, String description, String imageUrl, double latitude, double longitude) {
        this.title = title;
        this.description = description;
        this.imageUrl = imageUrl;
        this.latitude = latitude;
        this.longitude = longitude;
    }
}

