package com.taggo.controllers;

import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneController {

    private static Stage primaryStage;

    // Scene references
    private static Scene loginScene;
    private static Scene signupScene;
    private static Scene homeScene;
    private static Scene admindashboardScene;
    private static Scene forgotPasswordScene;
    private static Scene profileScene;
    private static Scene notificationScene;

    // Set the primary stage
    public static void setPrimaryStage(Stage stage) {
        primaryStage = stage;
    }

    // Get the primary stage
    public static Stage getPrimaryStage() {
        return primaryStage;
    }

    // Change scene globally
    public static void changeScene(Scene scene) {
        if (primaryStage != null && scene != null) {
            primaryStage.setScene(scene);
            primaryStage.centerOnScreen();
        } else {
            System.out.println("⚠️ Primary stage or scene is not set.");
        }
    }

    // Login scene
    public static void setLoginScene(Scene scene) {
        loginScene = scene;
    }

    public static Scene getLoginScene() {
        return loginScene;
    }

    // Signup scene
    public static void setSignupScene(Scene scene) {
        signupScene = scene;
    }

    public static Scene getSignupScene() {
        return signupScene;
    }

    // Home scene
    public static void setHomeScene(Scene scene) {
        homeScene = scene;
    }

    public static Scene getHomeScene() {
        return homeScene;
    }

    // Admin Dashboard
    public static void setAdminDashboardScene(Scene scene) {
        admindashboardScene = scene;
    }

    public static Scene getAdminDashboardScene() {
        return admindashboardScene;
    }

    // Forgot password scene
    public static void setForgotPasswordScene(Scene scene) {
        forgotPasswordScene = scene;
    }

    public static Scene getForgotPasswordScene() {
        return forgotPasswordScene;
    }

    // Profile scene
    public static void setProfileScene(Scene scene) {
        profileScene = scene;
    }

    public static Scene getProfileScene() {
        return profileScene;
    }

    // Notification scene
    public static void setNotificationScene(Scene scene) {
        notificationScene = scene;
    }

    public static Scene getNotificationScene() {
        return notificationScene;
    }
}