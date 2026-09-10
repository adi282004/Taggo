package com.taggo.views;

import com.taggo.Main;
import com.taggo.Model.AuthModel;
import com.taggo.controllers.AuthenticationLogin;
import com.taggo.controllers.SceneController;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.util.Duration;

public class LoginView {
    private Scene scene;

    public LoginView() {
        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: #F3EDE2;"); // Warm Cream

        Image bg = ImageUtil.loadImage("Assets/Images/new bg.jpg", 1300, 800, false, true);
        ImageView backgroundImage = new ImageView(bg);
        backgroundImage.setFitWidth(1300);
        backgroundImage.setFitHeight(800);
        backgroundImage.setPreserveRatio(false);

        HBox mainLayout = new HBox(40);
        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.setPadding(new Insets(40));

        // Left info column
        VBox infoContent = new VBox(15);
        infoContent.setAlignment(Pos.TOP_LEFT);
        infoContent.setPadding(new Insets(20));
        infoContent.setMaxWidth(550);

        Label appName = new Label("Welcome to TagGo");
        appName.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        appName.setTextFill(Color.web("#061103"));

        Label about = new Label();
        about.setWrapText(true);
        about.setFont(Font.font("Segoe UI", 15));
        about.setTextFill(Color.web("#030b01"));

        String fullText =
                "TagGo is your one-stop platform to explore unique places, "
                        + "book hotels, rent vehicles, and uncover offbeat experiences across Pune.\n\n"
                        + "🌟 Key Features:\n"
                        + "📍 Location-Based Discovery: Find hidden gems near you.\n"
                        + "💬 Real Local Insights: Honest recommendations and ratings.\n"
                        + "🖼️ High Quality Photos: Rich visuals of scenic places.\n"
                        + "🧭 Smart Navigation: Direct Google Maps route integration.\n"
                        + "🚗 Vehicle Rentals & Hotels: Seamless access to transport & stays.\n\n"
                        + "🌿 Discover the authentic charm of Pune with TagGo!";

        Timeline typewriter = new Timeline();
        final StringBuilder displayedText = new StringBuilder();
        int speed = 60;

        for (int i = 0; i < fullText.length(); i++) {
            final int index = i;
            Duration frameTime = Duration.millis(i * (1000.0 / speed));
            KeyFrame keyFrame = new KeyFrame(frameTime, e -> {
                displayedText.append(fullText.charAt(index));
                about.setText(displayedText.toString());
            });
            typewriter.getKeyFrames().add(keyFrame);
        }
        typewriter.play();
        infoContent.getChildren().addAll(appName, about);

        // Right login card
        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(35));
        layout.setMinWidth(420);
        layout.setMaxWidth(460);
        layout.setStyle(
                "-fx-background-color: rgba(243, 237, 226, 0.95);" +
                        "-fx-background-radius: 15;" +
                        "-fx-border-color: #BDC9A9;" +
                        "-fx-border-width: 2;" +
                        "-fx-border-radius: 15;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 15, 0.2, 0, 5);"
        );

        Label title = new Label("TagGo Login");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        title.setTextFill(Color.web("#3B5532"));

        TextField emailField = new TextField();
        emailField.setPromptText("Email (e.g., aditya@taggo.com)");
        emailField.setStyle(
                "-fx-font-size: 14;" +
                        "-fx-padding: 10;" +
                        "-fx-background-color: #E1D6BC;" +
                        "-fx-border-color: #5E6D50;" +
                        "-fx-border-radius: 8;" +
                        "-fx-background-radius: 8;" +
                        "-fx-text-fill: #3B5532;"
        );

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setStyle(
                "-fx-font-size: 14;" +
                        "-fx-padding: 10;" +
                        "-fx-background-color: #E1D6BC;" +
                        "-fx-border-color: #5E6D50;" +
                        "-fx-border-radius: 8;" +
                        "-fx-background-radius: 8;" +
                        "-fx-text-fill: #3B5532;"
        );

        ChoiceBox<String> roleChoiceBox = new ChoiceBox<>();
        roleChoiceBox.getItems().addAll("User", "Admin");
        roleChoiceBox.setValue("User");
        roleChoiceBox.setMaxWidth(Double.MAX_VALUE);
        roleChoiceBox.setStyle("-fx-background-color: #D9D4C1; -fx-font-weight: bold; -fx-text-fill: #3B5532; -fx-background-radius: 8; -fx-padding: 6;");

        Hyperlink forgotPasswordLink = new Hyperlink("Forgot Password?");
        forgotPasswordLink.setStyle(
                "-fx-text-fill: #748E63;" +
                        "-fx-font-size: 13;" +
                        "-fx-underline: true;"
        );

        forgotPasswordLink.setOnAction(e ->
                showAlert(Alert.AlertType.INFORMATION, "Password Recovery", "Password recovery link has been dispatched to your email if registered.")
        );

        Button loginBtn = new Button("Login");
        loginBtn.setMaxWidth(Double.MAX_VALUE);
        loginBtn.setStyle(
                "-fx-background-color: #748E63;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 15;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;" +
                        "-fx-padding: 10 20;"
        );

        loginBtn.setOnMouseEntered(e -> loginBtn.setStyle(
                "-fx-background-color: #5E6D50;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 15;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;" +
                        "-fx-padding: 10 20;"
        ));

        loginBtn.setOnMouseExited(e -> loginBtn.setStyle(
                "-fx-background-color: #748E63;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 15;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;" +
                        "-fx-padding: 10 20;"
        ));

        Button signupBtn = new Button("Don't have an account? Sign Up");
        signupBtn.setMaxWidth(Double.MAX_VALUE);
        signupBtn.setStyle(
                "-fx-background-color: #D9D4C1;" +
                        "-fx-text-fill: #3B5532;" +
                        "-fx-font-size: 13;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;" +
                        "-fx-padding: 8 15;"
        );
        signupBtn.setOnAction(e -> {
            if (SceneController.getSignupScene() != null) {
                SceneController.changeScene(SceneController.getSignupScene());
            } else {
                SceneController.changeScene(new SignupView().getScene());
            }
        });

        loginBtn.setOnAction(e -> {
            String email = emailField.getText().trim();
            String password = passwordField.getText();

            if (email.isEmpty() || password.isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Fields Missing", "Please enter both email and password.");
                return;
            }

            boolean loginOk = AuthenticationLogin.login(email, password);
            if (loginOk) {
                AuthModel.setEmail(email);
                String role = roleChoiceBox.getValue();
                if ("Admin".equalsIgnoreCase(role)) {
                    AdminDashboard adminDashboard = new AdminDashboard();
                    SceneController.setAdminDashboardScene(adminDashboard.getAdminDashboardScene());
                    Main.changeScene(SceneController.getAdminDashboardScene());
                } else {
                    HomeView homeView = new HomeView();
                    SceneController.setHomeScene(homeView.getScene());
                    Main.changeScene(SceneController.getHomeScene());
                }
            }
        });

        layout.getChildren().addAll(title, emailField, passwordField, roleChoiceBox, forgotPasswordLink, loginBtn, signupBtn);

        mainLayout.getChildren().addAll(infoContent, layout);
        root.getChildren().addAll(backgroundImage, mainLayout);

        scene = new Scene(root, 1300, 780);
    }

    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public Scene getScene() {
        return scene;
    }
}