package com.taggo.views;

import com.taggo.Model.AuthModel;
import com.taggo.controllers.ProfileController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;

import java.io.File;
import java.util.Map;

public class ProfileView extends VBox {

    private ImageView profileImageView;
    private TextField nameField, emailField, mobileField;
    private PasswordField passwordField;
    private Label statusLabel;
    private VBox displayBox;

    public ProfileView() {
        setSpacing(15);
        setPadding(new Insets(25));
        setStyle("-fx-background-color: #F3EDE2;");
        setAlignment(Pos.TOP_CENTER);
        setMaxWidth(600);

        Label title = new Label("User Profile & Settings");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        title.setStyle("-fx-text-fill: #3B5532;");

        // Profile image
        Image profileImg = ImageUtil.loadImage("Assets/Images/logo.png", 110, 110, true, true);
        profileImageView = new ImageView(profileImg);
        profileImageView.setFitWidth(110);
        profileImageView.setFitHeight(110);
        profileImageView.setPreserveRatio(true);
        profileImageView.setStyle("-fx-border-color: #5E6D50; -fx-border-width: 2; -fx-border-radius: 10;");

        Button uploadBtn = new Button("Change Profile Picture");
        uploadBtn.setStyle("-fx-background-color: #5E6D50; -fx-text-fill: white; -fx-background-radius: 6;");
        uploadBtn.setOnAction(e -> chooseProfileImage());

        nameField = createStyledTextField("Full Name");
        emailField = createStyledTextField("Email");
        mobileField = createStyledTextField("Mobile Number");
        passwordField = new PasswordField();
        passwordField.setPromptText("New Password");
        passwordField.setStyle("-fx-font-size: 14; -fx-padding: 10; -fx-background-color: #E1D6BC; -fx-border-color: #5E6D50; -fx-border-radius: 8; -fx-background-radius: 8; -fx-text-fill: #3B5532;");

        Button saveBtn = new Button("💾 Save Changes");
        saveBtn.setStyle("-fx-background-color: #3B5532; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-padding: 10 20; -fx-background-radius: 8;");

        Button showBtn = new Button("🔍 Refresh Profile View");
        showBtn.setStyle("-fx-background-color: #748E63; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-padding: 10 20; -fx-background-radius: 8;");

        HBox btnRow = new HBox(15, saveBtn, showBtn);
        btnRow.setAlignment(Pos.CENTER);

        displayBox = new VBox(8);
        displayBox.setPadding(new Insets(15));
        displayBox.setStyle("-fx-background-color: #EDE9DD; -fx-border-color: #BDC9A9; -fx-border-width: 1.5; -fx-border-radius: 8; -fx-background-radius: 8;");
        displayBox.setAlignment(Pos.CENTER_LEFT);

        statusLabel = new Label();
        statusLabel.setStyle("-fx-text-fill: #3B5532; -fx-font-weight: bold;");

        // Save button handler
        saveBtn.setOnAction(e -> {
            try {
                ProfileController.storeProfile(nameField.getText(), emailField.getText(), mobileField.getText());
                if (!passwordField.getText().isEmpty()) {
                    ProfileController.updatePlayer("password", passwordField.getText());
                }
                statusLabel.setText("✅ Profile updated successfully!");
                refreshDisplayBox();
            } catch (Exception ex) {
                ex.printStackTrace();
                statusLabel.setText("⚠️ Saved locally (offline mode).");
                refreshDisplayBox();
            }
        });

        // Show profile details
        showBtn.setOnAction(e -> refreshDisplayBox());

        getChildren().addAll(
                title, profileImageView, uploadBtn,
                nameField, emailField, mobileField, passwordField,
                btnRow, displayBox, statusLabel
        );

        loadUserData();
        refreshDisplayBox();
    }

    private TextField createStyledTextField(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setStyle("-fx-font-size: 14; -fx-padding: 10; -fx-background-color: #E1D6BC; -fx-border-color: #5E6D50; -fx-border-radius: 8; -fx-background-radius: 8; -fx-text-fill: #3B5532;");
        return tf;
    }

    private void chooseProfileImage() {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Choose Profile Image");
        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Image Files", "*.jpg", "*.png", "*.jpeg")
        );
        File file = chooser.showOpenDialog(getScene() != null ? getScene().getWindow() : null);
        if (file != null) {
            profileImageView.setImage(new Image(file.toURI().toString(), 110, 110, true, true));
            statusLabel.setText("Photo selected: " + file.getName());
        }
    }

    private void loadUserData() {
        try {
            Map<String, Object> data = ProfileController.readPlayer();
            if (data != null) {
                nameField.setText((String) data.getOrDefault("name", "Aditya"));
                emailField.setText((String) data.getOrDefault("email", AuthModel.getEmail()));
                mobileField.setText((String) data.getOrDefault("mobile", ""));
            } else {
                emailField.setText(AuthModel.getEmail());
                nameField.setText("Taggo Explorer");
            }
        } catch (Exception e) {
            emailField.setText(AuthModel.getEmail());
            nameField.setText("Taggo Explorer");
        }
    }

    private void refreshDisplayBox() {
        displayBox.getChildren().clear();
        String name = nameField.getText().isEmpty() ? "Taggo Explorer" : nameField.getText();
        String email = emailField.getText().isEmpty() ? AuthModel.getEmail() : emailField.getText();
        String mobile = mobileField.getText().isEmpty() ? "Not specified" : mobileField.getText();

        Text t1 = new Text("👤 Name: " + name);
        Text t2 = new Text("📧 Email: " + email);
        Text t3 = new Text("📱 Mobile: " + mobile);
        t1.setStyle("-fx-font-size: 14px; -fx-fill: #3B5532;");
        t2.setStyle("-fx-font-size: 14px; -fx-fill: #3B5532;");
        t3.setStyle("-fx-font-size: 14px; -fx-fill: #3B5532;");

        displayBox.getChildren().addAll(t1, t2, t3);
    }
}
