package com.taggo.controllers;

import com.taggo.Main;
import com.taggo.Model.AuthModel;
import javafx.scene.control.Alert;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

public class AuthenticationSignup {

    private static final String API_KEY = "AIzaSyDP0NdwSs5Bi-CzRojA16FeakKwmqxmKAQ";

    public static boolean signup(String email, String password, File selectedProfileImage, String role) {
        try {
            URL url = new URL("https://identitytoolkit.googleapis.com/v1/accounts:signUp?key=" + API_KEY);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            String jsonInputString = String.format(
                "{\"email\":\"%s\",\"password\":\"%s\",\"returnSecureToken\":true}",
                email, password
            );

            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonInputString.getBytes(StandardCharsets.UTF_8);
                os.write(input, 0, input.length);
            }

            int code = conn.getResponseCode();
            if (code == 200) {
                AuthModel.setEmail(email);
                showAlert(Alert.AlertType.INFORMATION, "Signup Successful", "Account created for " + email + "!");

                if (selectedProfileImage != null) {
                    uploadProfileImageToFirebaseStorage(selectedProfileImage, email);
                }
                return true;
            } else {
                InputStream errorStream = conn.getErrorStream();
                String errorResponse = "";
                if (errorStream != null) {
                    errorResponse = new BufferedReader(
                        new InputStreamReader(errorStream, StandardCharsets.UTF_8)
                    ).lines().collect(Collectors.joining("\n"));
                }
                String userMessage = "Signup failed: " + errorResponse;
                if (errorResponse.contains("EMAIL_EXISTS")) {
                    userMessage = "This email is already registered. Please login instead.";
                } else if (errorResponse.contains("WEAK_PASSWORD")) {
                    userMessage = "Password is too weak. Please use at least 6 characters.";
                }
                showAlert(Alert.AlertType.ERROR, "Signup Failed", userMessage);
                return false;
            }

        } catch (Exception ex) {
            System.err.println("Signup connection error: " + ex.getMessage());
            AuthModel.setEmail(email);
            showAlert(Alert.AlertType.WARNING, "Offline Mode", "Could not reach auth server. Created local session.");
            return true;
        }
    }

    private static void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private static void uploadProfileImageToFirebaseStorage(File imageFile, String userEmail) {
        System.out.println("ℹ️ Profile image selected: " + imageFile.getAbsolutePath() + " for: " + userEmail);
    }
}