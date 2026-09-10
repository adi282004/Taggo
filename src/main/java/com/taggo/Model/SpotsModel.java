package com.taggo.Model;

public class SpotsModel {
    private String id;
    private String name;
    private String description;
    private String imageUrl;
    private String location;
    private String adminEmail;

    // No-arg constructor (required for Firebase deserialization)
    public SpotsModel() {}

    // Parameterized constructor
    public SpotsModel(String id, String name, String description, String imageUrl, String location, String adminEmail) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.imageUrl = imageUrl;
        this.location = location;
        this.adminEmail = adminEmail;
    }

    public SpotsModel(String name, String description, String imageUrl, String location) {
        this.name = name;
        this.description = description;
        this.imageUrl = imageUrl;
        this.location = location;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getTitle() { return name; }
    public void setTitle(String title) { this.name = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getAdminEmail() { return adminEmail; }
    public void setAdminEmail(String adminEmail) { this.adminEmail = adminEmail; }
}
