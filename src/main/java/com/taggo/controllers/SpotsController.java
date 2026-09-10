package com.taggo.controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import com.taggo.Model.AuthModel;

public class SpotsController {

    private static final List<Map<String, Object>> inMemorySpots = new ArrayList<>();

    static {
        // Default in-memory spots if offline
        addInMemorySpot("1", "Baner Hill", "Pune", "A peaceful hill offering panoramic views of Pune city. Ideal for morning treks, sunset views, and birdwatching.", "Assets/Gems/Baner Hill.jpg");
        addInMemorySpot("2", "Khadakwasla", "Pune", "Calm and scenic backwaters near the dam, perfect for evening walks and picnics. Offers boating and street food.", "Assets/Gems/Khadakwasla.jpg");
        addInMemorySpot("3", "Vetal Tekdi", "Pune", "Popular for morning treks and lush greenery, Vetal Tekdi is the highest point in Pune.", "Assets/Gems/Vetal Tekdi.jpg");
        addInMemorySpot("4", "Ramdara Temple", "Pune", "A great place for peaceful visits and a relaxing spiritual experience surrounded by a serene lake.", "Assets/Gems/Ramdara Temple.jpg");
        addInMemorySpot("5", "Mulshi Dam", "Pune", "Perfect picnic spot by the calm waters of the dam surrounded by Sahyadri hills.", "Assets/Gems/Mulshi Dam.jpg");
    }

    private static void addInMemorySpot(String id, String name, String location, String description, String imageUrl) {
        Map<String, Object> spot = new HashMap<>();
        spot.put("id", id);
        spot.put("name", name);
        spot.put("location", location);
        spot.put("description", description);
        spot.put("imageUrl", imageUrl);
        spot.put("adminEmail", "admin@taggo.com");
        inMemorySpots.add(spot);
    }

    // ✅ Store spot in both collections with same ID
    public static void storeSpots(String name, String location, String description, String imageUrl) throws Exception {
        Firestore db = FirebaseUtil.getDb();
        String adminEmail = AuthModel.getEmail() != null ? AuthModel.getEmail() : "admin@taggo.com";

        String spotId = String.valueOf(System.currentTimeMillis());

        Map<String, Object> spotData = new HashMap<>();
        spotData.put("id", spotId);
        spotData.put("name", name);
        spotData.put("location", location);
        spotData.put("description", description);
        spotData.put("imageUrl", imageUrl);
        spotData.put("adminEmail", adminEmail);

        inMemorySpots.add(spotData);

        if (db != null) {
            try {
                DocumentReference newSpotRef = db.collection("adminSpots").document(spotId);
                newSpotRef.set(spotData).get();

                db.collection("Admin")
                    .document(adminEmail)
                    .collection("spot")
                    .document(spotId)
                    .set(spotData)
                    .get();
            } catch (Exception e) {
                System.err.println("Failed to write to Firestore: " + e.getMessage());
            }
        }
    }

    // ✅ Get all spots from all admins (for HomeView)
    public static List<Map<String, Object>> getAllSpotsFromAllAdmins() throws Exception {
        Firestore db = FirebaseUtil.getDb();
        if (db == null) {
            return new ArrayList<>(inMemorySpots);
        }

        try {
            List<Map<String, Object>> allSpots = new ArrayList<>();
            ApiFuture<QuerySnapshot> futureAdmins = db.collection("Admin").get();
            List<QueryDocumentSnapshot> adminDocs = futureAdmins.get().getDocuments();

            for (QueryDocumentSnapshot adminDoc : adminDocs) {
                String adminEmail = adminDoc.getId();

                ApiFuture<QuerySnapshot> futureSpots = db
                    .collection("Admin")
                    .document(adminEmail)
                    .collection("spot")
                    .get();

                List<QueryDocumentSnapshot> spotDocs = futureSpots.get().getDocuments();

                for (QueryDocumentSnapshot spotDoc : spotDocs) {
                    Map<String, Object> spotData = new HashMap<>(spotDoc.getData());
                    spotData.put("adminEmail", adminEmail);
                    allSpots.add(spotData);
                }
            }

            return allSpots.isEmpty() ? new ArrayList<>(inMemorySpots) : allSpots;
        } catch (Exception e) {
            System.err.println("Error fetching spots: " + e.getMessage());
            return new ArrayList<>(inMemorySpots);
        }
    }

    // ✅ Get all spots from global collection with IDs (for AdminDashboard)
    public static List<Map<String, Object>> getAllSpotsWithId() throws Exception {
        Firestore db = FirebaseUtil.getDb();
        if (db == null) {
            return new ArrayList<>(inMemorySpots);
        }

        try {
            List<Map<String, Object>> list = new ArrayList<>();
            ApiFuture<QuerySnapshot> future = db.collection("adminSpots").get();
            List<QueryDocumentSnapshot> docs = future.get().getDocuments();

            for (QueryDocumentSnapshot doc : docs) {
                Map<String, Object> spot = new HashMap<>(doc.getData());
                spot.put("id", doc.getId());
                list.add(spot);
            }
            return list.isEmpty() ? new ArrayList<>(inMemorySpots) : list;
        } catch (Exception e) {
            System.err.println("Error fetching spots with ID: " + e.getMessage());
            return new ArrayList<>(inMemorySpots);
        }
    }

    // ✅ Update spot in both collections
    public static void updateSpot(String id, String name, String description, String location, String imageUrl) throws Exception {
        Firestore db = FirebaseUtil.getDb();
        String adminEmail = AuthModel.getEmail() != null ? AuthModel.getEmail() : "admin@taggo.com";

        // Update in-memory
        for (Map<String, Object> spot : inMemorySpots) {
            if (id.equals(spot.get("id"))) {
                spot.put("name", name);
                spot.put("description", description);
                spot.put("location", location);
                spot.put("imageUrl", imageUrl);
                break;
            }
        }

        if (db != null) {
            try {
                Map<String, Object> data = new HashMap<>();
                data.put("name", name);
                data.put("description", description);
                data.put("location", location);
                data.put("imageUrl", imageUrl);

                db.collection("adminSpots").document(id).update(data).get();
                db.collection("Admin").document(adminEmail).collection("spot").document(id).update(data).get();
            } catch (Exception e) {
                System.err.println("Failed to update spot in Firestore: " + e.getMessage());
            }
        }
    }

    // ✅ Delete spot from both collections
    public static void deleteSpot(String id) throws Exception {
        Firestore db = FirebaseUtil.getDb();
        String adminEmail = AuthModel.getEmail() != null ? AuthModel.getEmail() : "admin@taggo.com";

        inMemorySpots.removeIf(s -> id.equals(s.get("id")));

        if (db != null) {
            try {
                db.collection("adminSpots").document(id).delete().get();
                db.collection("Admin").document(adminEmail).collection("spot").document(id).delete().get();
            } catch (Exception e) {
                System.err.println("Failed to delete spot in Firestore: " + e.getMessage());
            }
        }
    }
}
