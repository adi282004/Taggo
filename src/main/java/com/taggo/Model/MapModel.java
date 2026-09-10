package com.taggo.Model;

import java.util.ArrayList;
import java.util.List;

public class MapModel {
    private String name;
    private String location;
    private String description;
    private String imageUrl;

    private static final List<String> gemList = new ArrayList<>();

    public MapModel() {}

    public MapModel(String name, String location, String description, String imageUrl) {
        this.name = name;
        this.location = location;
        this.description = description;
        this.imageUrl = imageUrl;
    }

    public MapModel(String... gemNames) {
        gemList.clear();
        if (gemNames != null) {
            for (String g : gemNames) {
                gemList.add(g);
            }
        }
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public static List<String> getGemList() {
        return gemList;
    }

    public static String getName1() {
        return !gemList.isEmpty() ? gemList.get(0) : "Baner Hill";
    }
}
