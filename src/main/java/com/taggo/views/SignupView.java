package com.taggo.views;

import com.taggo.Main;
import com.taggo.Model.AuthModel;
import com.taggo.Model.ProfileModel;
import com.taggo.controllers.AuthenticationSignup;
import com.taggo.controllers.ProfileController;
import com.taggo.controllers.SceneController;
import javafx.animation.*;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.FileChooser;
import javafx.util.Duration;

import java.io.File;

public class SignupView {
    private Scene scene;
    private File selectedProfileImage;
    private String selectedRole = "User";

    public SignupView() {
        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: #F3EDE2;");

        Image bg = ImageUtil.loadImage("Assets/Images/new bg.jpg", 1300, 800, false, true);
        ImageView backgroundImage = new ImageView(bg);
        backgroundImage.setFitWidth(1300);
        backgroundImage.setFitHeight(800);
        backgroundImage.setPreserveRatio(false);

        HBox mainLayout = new HBox(40);
        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.setPadding(new Insets(40));

        VBox formLayout = new VBox(15);
        formLayout.setAlignment(Pos.CENTER);
        formLayout.setPadding(new Insets(30));
        formLayout.setMinWidth(480);
        formLayout.setMaxWidth(520);
        formLayout.setStyle("-fx-background-color: rgba(243, 237, 226, 0.95); -fx-background-radius: 16; -fx-border-color: #BDC9A9; -fx-border-width: 2; -fx-border-radius: 16; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 10, 0, 0, 4);");

        Label title = new Label("Create an Account");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 26));
        title.setTextFill(Color.web("#3B5532"));

        // Profile image
        Image profileImage = ImageUtil.loadImage("Assets/Images/logo.png", 90, 90, true, true);
        ImageView profileImageView = new ImageView(profileImage);
        profileImageView.setFitWidth(90);
        profileImageView.setFitHeight(90);

        Circle clip = new Circle(45, 45, 45);
        profileImageView.setClip(clip);

        Circle borderCircle = new Circle(45);
        borderCircle.setStroke(Color.web("#BDC9A9"));
        borderCircle.setFill(Color.TRANSPARENT);
        borderCircle.setStrokeWidth(3);

        ScaleTransition scaleTransition = new ScaleTransition(Duration.seconds(2), borderCircle);
        scaleTransition.setFromX(1);
        scaleTransition.setFromY(1);
        scaleTransition.setToX(1.08);
        scaleTransition.setToY(1.08);
        scaleTransition.setAutoReverse(true);
        scaleTransition.setCycleCount(Animation.INDEFINITE);
        scaleTransition.play();

        StackPane profileImageContainer = new StackPane(borderCircle, profileImageView);
        profileImageContainer.setMinSize(90, 90);
        profileImageContainer.setMaxSize(90, 90);
        profileImageContainer.setStyle("-fx-effect: dropshadow(gaussian, #BDC9A9, 6, 0.3, 0, 2);");

        Button uploadImageBtn = new Button("Upload Profile Photo");
        uploadImageBtn.setStyle("-fx-background-color: #748E63; -fx-text-fill: white; -fx-background-radius: 8; -fx-font-weight: bold;");
        uploadImageBtn.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Select Profile Image");
            fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg"));
            selectedProfileImage = fileChooser.showOpenDialog(null);
            if (selectedProfileImage != null) {
                Image image = new Image(selectedProfileImage.toURI().toString(), 90, 90, false, true);
                profileImageView.setImage(image);
            }
        });

        VBox imageBox = new VBox(8, profileImageContainer, uploadImageBtn);
        imageBox.setAlignment(Pos.CENTER);

        TextField nameField = new TextField();
        nameField.setPromptText("Full Name");

        TextField emailField = new TextField();
        emailField.setPromptText("Email Address");

        TextField mobileField = new TextField();
        mobileField.setPromptText("Mobile Number");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        PasswordField confirmPasswordField = new PasswordField();
        confirmPasswordField.setPromptText("Confirm Password");

        for (Control field : new Control[]{nameField, emailField, mobileField, passwordField, confirmPasswordField}) {
            field.setStyle("-fx-font-size: 13; -fx-padding: 8 10; -fx-background-color: #E1D6BC; -fx-border-color: #5E6D50; -fx-border-radius: 8; -fx-background-radius: 8; -fx-text-fill: #3B5532;");
        }

        // ChoiceBox for Role Selection
        Label roleLabel = new Label("Select Role:");
        roleLabel.setTextFill(Color.web("#3B5532"));
        roleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));

        ChoiceBox<String> roleChoiceBox = new ChoiceBox<>();
        roleChoiceBox.getItems().addAll("User", "Admin");
        roleChoiceBox.setValue("User");
        roleChoiceBox.setMaxWidth(Double.MAX_VALUE);
        roleChoiceBox.setStyle("-fx-background-color: #D9D4C1; -fx-font-weight: bold; -fx-text-fill: #3B5532; -fx-background-radius: 8; -fx-padding: 5;");
        roleChoiceBox.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> selectedRole = newVal);

        VBox roleBox = new VBox(3, roleLabel, roleChoiceBox);
        roleBox.setAlignment(Pos.CENTER_LEFT);

        // Sign Up button
        Button createAccountBtn = new Button("Create Account");
        createAccountBtn.setMaxWidth(Double.MAX_VALUE);
        createAccountBtn.setStyle("-fx-background-color: #748E63; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14; -fx-background-radius: 8; -fx-padding: 10 20;");

        createAccountBtn.setOnAction(e -> {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String mobile = mobileField.getText().trim();
            String password = passwordField.getText();
            String confirmPassword = confirmPasswordField.getText();

            if (email.isEmpty() || password.isEmpty() || name.isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Required Fields Missing", "Please enter your name, email, and password.");
                return;
            }

            if (!password.equals(confirmPassword)) {
                showAlert(Alert.AlertType.WARNING, "Password Mismatch", "Passwords do not match. Please verify.");
                return;
            }

            boolean ok = AuthenticationSignup.signup(email, password, selectedProfileImage, selectedRole);
            if (ok) {
                AuthModel.setEmail(email);
                try {
                    if ("Admin".equalsIgnoreCase(selectedRole)) {
                        ProfileController.storeAdminProfile(name, email, mobile);
                    } else {
                        ProfileController.storeProfile(name, email, mobile);
                    }
                } catch (Exception ex) {
                    System.err.println("Profile store info: " + ex.getMessage());
                }

                if ("Admin".equalsIgnoreCase(selectedRole)) {
                    AdminDashboard admin = new AdminDashboard();
                    SceneController.setAdminDashboardScene(admin.getAdminDashboardScene());
                    Main.changeScene(SceneController.getAdminDashboardScene());
                } else {
                    HomeView home = new HomeView();
                    SceneController.setHomeScene(home.getScene());
                    Main.changeScene(SceneController.getHomeScene());
                }
            }
        });

        Button backBtn = new Button("← Back to Login");
        backBtn.setMaxWidth(Double.MAX_VALUE);
        backBtn.setStyle("-fx-background-color: #D9D4C1; -fx-text-fill: #3B5532; -fx-font-weight: bold; -fx-font-size: 13; -fx-background-radius: 8; -fx-padding: 8 15;");
        backBtn.setOnAction(e -> {
            if (SceneController.getLoginScene() != null) {
                SceneController.changeScene(SceneController.getLoginScene());
            } else {
                SceneController.changeScene(new LoginView().getScene());
            }
        });

        formLayout.getChildren().addAll(title, imageBox, nameField, emailField, mobileField,
                passwordField, confirmPasswordField, roleBox, createAccountBtn, backBtn);

        // Slideshow
        ImageView slideshow = new ImageView();
        slideshow.setFitWidth(320);
        slideshow.setFitHeight(460);
        slideshow.setPreserveRatio(true);

        String[] slideshowPaths = {
                "Assets/Images/ganpati.jpeg",
                "Assets/Images/mandai.jpeg",
                "Assets/Images/swami.jpeg",
                "Assets/Images/ssd.jpeg",
                "Assets/Images/wada.jpeg",
                "Assets/Images/Singhgad.jpeg"
        };

        final int[] currentIndex = {0};
        slideshow.setImage(ImageUtil.loadImage(slideshowPaths[0], 320, 460, true, true));

        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(3.5), event -> {
            currentIndex[0] = (currentIndex[0] + 1) % slideshowPaths.length;
            FadeTransition fadeOut = new FadeTransition(Duration.millis(400), slideshow);
            fadeOut.setFromValue(1.0);
            fadeOut.setToValue(0.0);
            FadeTransition fadeIn = new FadeTransition(Duration.millis(400), slideshow);
            fadeIn.setFromValue(0.0);
            fadeIn.setToValue(1.0);
            fadeOut.setOnFinished(ev -> {
                slideshow.setImage(ImageUtil.loadImage(slideshowPaths[currentIndex[0]], 320, 460, true, true));
                fadeIn.play();
            });
            fadeOut.play();
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        VBox slideshowBox = new VBox(slideshow);
        slideshowBox.setAlignment(Pos.CENTER);
        slideshowBox.setPadding(new Insets(20));
        slideshowBox.setStyle("-fx-background-color: rgba(243, 237, 226, 0.85); -fx-border-color: #BDC9A9; -fx-border-width: 2; -fx-border-radius: 12; -fx-background-radius: 12; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 10, 0.3, 0, 4);");

        mainLayout.getChildren().addAll(formLayout, slideshowBox);
        root.getChildren().addAll(backgroundImage, mainLayout);
        scene = new Scene(root, 1300, 780);
    }

    public Scene getScene() {
        return scene;
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}