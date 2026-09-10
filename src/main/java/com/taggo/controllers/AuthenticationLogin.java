package com.taggo.controllers;

import com.taggo.Main;
import com.taggo.Model.AuthModel;
import javafx.scene.control.Alert;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.stream.Collectors;

public class AuthenticationLogin {

    private static final String API_KEY = "AIzaSyDP0NdwSs5Bi-CzRojA16FeakKwmqxmKAQ";

    public static boolean login(String email, String password) {
        try {
            URL url = new URL("https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key=" + API_KEY);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            String jsonInputString = String.format(
                    "{\"email\":\"%s\",\"password\":\"%s\",\"returnSecureToken\":true}",
                    email, password
            );

            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonInputString.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            int code = conn.getResponseCode();
            if (code == 200) {
                AuthModel.setEmail(email);
                showAlert(Alert.AlertType.INFORMATION, "Login Successful", "Welcome back, " + email + "!");
                return true;
            } else {
                InputStream errorStream = conn.getErrorStream();
                String errorResponse = "";
                if (errorStream != null) {
                    errorResponse = new BufferedReader(new InputStreamReader(errorStream))
                            .lines().collect(Collectors.joining("\n"));
                }

                String userMessage = "Login failed. Invalid Password or Email.";

                if (errorResponse.contains("EMAIL_NOT_FOUND")) {
                    userMessage = "Email not registered. Please sign up first.";
                } else if (errorResponse.contains("INVALID_PASSWORD") || errorResponse.contains("INVALID_LOGIN_CREDENTIALS")) {
                    userMessage = "Incorrect password. Please try again.";
                } else if (errorResponse.contains("USER_DISABLED")) {
                    userMessage = "Your account has been disabled. Contact support.";
                }

                showAlert(Alert.AlertType.ERROR, "Login Failed", userMessage);
                return false;
            }
        } catch (Exception ex) {
            System.err.println("Login connection error: " + ex.getMessage());
            // Fallback for demo/offline test
            AuthModel.setEmail(email);
            showAlert(Alert.AlertType.WARNING, "Offline Mode", "Could not reach auth server. Logged in in offline mode.");
            return true;
        }
    }

    private static void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
