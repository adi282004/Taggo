package com.taggo.controllers;

import java.util.HashMap;
import java.util.Map;

import com.google.cloud.firestore.DocumentSnapshot;
import com.taggo.Model.AuthModel;

public class ProfileController {

    public static void storeProfile(String name, String email, String mobile) throws Exception {
        if (FirebaseUtil.db == null) {
            System.out.println("ℹ️ Firebase is offline. Skipping remote profile store for: " + email);
            return;
        }
        String docId = (email != null && !email.trim().isEmpty()) ? email : AuthModel.getEmail();
        if (docId == null || docId.trim().isEmpty()) return;

        Map<String, Object> profileData = new HashMap<>();
        profileData.put("name", name);
        profileData.put("email", email);
        profileData.put("mobile", mobile);
        FirebaseUtil.db.collection("User").document(docId).set(profileData).get();
    }

    public static void storeAdminProfile(String name, String email, String mobile) throws Exception {
        if (FirebaseUtil.db == null) {
            System.out.println("ℹ️ Firebase is offline. Skipping remote admin profile store for: " + email);
            return;
        }
        String docId = (email != null && !email.trim().isEmpty()) ? email : AuthModel.getEmail();
        if (docId == null || docId.trim().isEmpty()) return;

        Map<String, Object> profileData = new HashMap<>();
        profileData.put("name", name);
        profileData.put("email", email);
        profileData.put("mobile", mobile);
        FirebaseUtil.db.collection("Admin").document(docId).set(profileData).get();
    }

    public static Map<String, Object> readPlayer() throws Exception {
        if (FirebaseUtil.db == null) {
            Map<String, Object> defaultData = new HashMap<>();
            defaultData.put("name", "Taggo Explorer");
            defaultData.put("email", AuthModel.getEmail());
            defaultData.put("mobile", "+91 9876543210");
            return defaultData;
        }
        String email = AuthModel.getEmail();
        if (email == null || email.trim().isEmpty()) {
            return null;
        }
        DocumentSnapshot document = FirebaseUtil.db.collection("User").document(email).get().get();
        if (document != null && document.exists()) {
            return document.getData();
        } else {
            Map<String, Object> defaultData = new HashMap<>();
            defaultData.put("name", "User");
            defaultData.put("email", email);
            defaultData.put("mobile", "");
            return defaultData;
        }
    }

    public static void updatePlayer(String field, Object newValue) throws Exception {
        if (FirebaseUtil.db == null) {
            System.out.println("ℹ️ Firebase is offline. Simulating update: " + field + " = " + newValue);
            return;
        }
        String email = AuthModel.getEmail();
        if (email == null || email.trim().isEmpty()) return;

        Map<String, Object> updates = new HashMap<>();
        updates.put(field, newValue);
        FirebaseUtil.db.collection("User").document(email).update(updates).get();
    }
}
