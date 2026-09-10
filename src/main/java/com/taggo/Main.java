package com.taggo;

import com.taggo.controllers.FirebaseUtil;
import com.taggo.controllers.SceneController;
import com.taggo.views.AdminDashboard;
import com.taggo.views.HomeView;
import com.taggo.views.LoginView;
import com.taggo.views.SignupView;
import com.taggo.views.WelcomeView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        SceneController.setPrimaryStage(primaryStage);

        // Pre-configure initial scenes
        SceneController.setLoginScene(new LoginView().getScene());
        SceneController.setSignupScene(new SignupView().getScene());
        SceneController.setHomeScene(new HomeView().getScene());
        SceneController.setAdminDashboardScene(new AdminDashboard().getAdminDashboardScene());

        primaryStage.setTitle("TagGo - Discover Hidden Gems");
        primaryStage.setWidth(1300);
        primaryStage.setHeight(820);
        primaryStage.setResizable(true);

        WelcomeView welcome = new WelcomeView();
        welcome.start(primaryStage);
    }

    public static void changeScene(Scene scene) {
        SceneController.changeScene(scene);
    }

    public static void main(String[] args) {
        try {
            FirebaseUtil.initializeFirebase();
        } catch (Exception e) {
            System.err.println("Firebase init info: " + e.getMessage());
        }
        launch(args);
    }
}