package com.taggo.controllers;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;
import com.taggo.Model.AuthModel;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Map;

public class FirebaseUtil {

    public static Firestore db;

    // 🔹 Call this once during app startup
    public static void initializeFirebase() {
        try {
            if (FirebaseApp.getApps().isEmpty()) {
                InputStream serviceAccountStream = null;

                // 1. Try classpath resource
                serviceAccountStream = FirebaseUtil.class.getClassLoader().getResourceAsStream("myfxproject-32f62-firebase-adminsdk-fbsvc-4e1916b7ab.json");

                // 2. Try common relative file paths if not found on classpath
                if (serviceAccountStream == null) {
                    String[] paths = {
                            "taggo/src/main/resources/myfxproject-32f62-firebase-adminsdk-fbsvc-4e1916b7ab.json",
                            "src/main/resources/myfxproject-32f62-firebase-adminsdk-fbsvc-4e1916b7ab.json",
                            "target/classes/myfxproject-32f62-firebase-adminsdk-fbsvc-4e1916b7ab.json"
                    };
                    for (String path : paths) {
                        File file = new File(path);
                        if (file.exists()) {
                            serviceAccountStream = new FileInputStream(file);
                            break;
                        }
                    }
                }

                if (serviceAccountStream != null) {
                    FirebaseOptions options = FirebaseOptions.builder()
                            .setCredentials(GoogleCredentials.fromStream(serviceAccountStream))
                            .build();
                    FirebaseApp.initializeApp(options);
                    db = FirestoreClient.getFirestore();
                    System.out.println("✅ Firebase Admin initialized successfully!");
                } else {
                    System.out.println("⚠️ Firebase credentials JSON file not found. App will run in offline mode.");
                }
            } else {
                db = FirestoreClient.getFirestore();
            }
        } catch (Exception e) {
            System.err.println("⚠️ Warning: Firebase initialization failed: " + e.getMessage());
            db = null;
        }
    }

    public static Firestore getDb() {
        return db;
    }

    // 🔹 Read player data
    public static Map<String, Object> readSpots() throws Exception {
        if (db == null || AuthModel.getEmail() == null || AuthModel.getEmail().trim().isEmpty()) {
            return null;
        }
        DocumentSnapshot document = db.collection("spot").document(AuthModel.getEmail()).get().get();
        if (document.exists()) {
            return document.getData();
        } else {
            return null;
        }
    }
}
