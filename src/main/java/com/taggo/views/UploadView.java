package com.taggo.views;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.FileChooser;

import java.io.File;

public class UploadView extends VBox {

    private ImageView previewImage;
    private TextArea reviewArea;
    private TextField placeField;
    private File selectedImage;
    private int selectedRating = 5;
    private final Button[] starButtons = new Button[5];

    public UploadView() {
        setPadding(new Insets(20));
        setSpacing(15);
        setAlignment(Pos.TOP_CENTER);
        setStyle("-fx-background-color: #F3EDE2;");
        setMaxWidth(650);

        Label title = new Label("Share a Hidden Gem Review");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        title.setTextFill(Color.web("#3B5532"));

        placeField = new TextField();
        placeField.setPromptText("Place / Spot Name (e.g. Tamhini Ghat)");
        placeField.setStyle("-fx-font-size: 14px; -fx-padding: 8 12; -fx-background-color: white; -fx-border-color: #BDC9A9; -fx-border-radius: 6; -fx-background-radius: 6;");

        // Image Preview
        previewImage = new ImageView();
        previewImage.setImage(ImageUtil.createPlaceholder(260, 160));
        previewImage.setFitWidth(260);
        previewImage.setFitHeight(160);
        previewImage.setPreserveRatio(true);
        previewImage.setStyle("-fx-border-color: #BDC9A9; -fx-border-width: 2; -fx-border-radius: 8;");

        // Upload Button
        Button uploadBtn = new Button("📷 Choose Photo");
        uploadBtn.setCursor(Cursor.HAND);
        uploadBtn.setStyle("-fx-background-color: #748E63; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 8 16;");
        uploadBtn.setOnAction(e -> chooseImage());

        // Star Rating Row
        HBox starRow = new HBox(8);
        starRow.setAlignment(Pos.CENTER);
        Label ratingLabel = new Label("Rating: ");
        ratingLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #3B5532;");
        starRow.getChildren().add(ratingLabel);

        for (int i = 0; i < 5; i++) {
            final int index = i + 1;
            Button star = new Button("★");
            star.setFont(Font.font("Arial", 22));
            star.setStyle("-fx-background-color: transparent; -fx-text-fill: #FFD700; -fx-padding: 2;");
            star.setCursor(Cursor.HAND);

            star.setOnAction(e -> {
                selectedRating = index;
                updateStars();
            });

            starButtons[i] = star;
            starRow.getChildren().add(star);
        }

        // Review TextArea
        reviewArea = new TextArea();
        reviewArea.setPromptText("Write your experience, travel tips, best time to visit...");
        reviewArea.setPrefSize(450, 110);
        reviewArea.setWrapText(true);
        reviewArea.setStyle("-fx-background-color: white; -fx-background-radius: 8; -fx-border-color: #BDC9A9; -fx-border-radius: 8;");

        // Submit Button
        Button submitBtn = new Button("🚀 Submit Review");
        submitBtn.setCursor(Cursor.HAND);
        submitBtn.setStyle("-fx-background-color: #3B5532; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 8; -fx-padding: 10 25;");
        submitBtn.setOnAction(e -> handleSubmit());

        VBox box = new VBox(12, title, placeField, previewImage, uploadBtn, starRow, reviewArea, submitBtn);
        box.setAlignment(Pos.CENTER);
        getChildren().add(box);
    }

    private void updateStars() {
        for (int i = 0; i < 5; i++) {
            if (i < selectedRating) {
                starButtons[i].setText("★");
                starButtons[i].setStyle("-fx-background-color: transparent; -fx-text-fill: #FFD700; -fx-padding: 2;");
            } else {
                starButtons[i].setText("☆");
                starButtons[i].setStyle("-fx-background-color: transparent; -fx-text-fill: #CCCCCC; -fx-padding: 2;");
            }
        }
    }

    private void chooseImage() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Spot Photo");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Image Files", "*.jpg", "*.jpeg", "*.png")
        );

        File file = fileChooser.showOpenDialog(getScene() != null ? getScene().getWindow() : null);
        if (file != null) {
            selectedImage = file;
            previewImage.setImage(new Image(file.toURI().toString(), 260, 160, true, true));
        }
    }

    private void handleSubmit() {
        String place = placeField.getText().trim();
        String reviewText = reviewArea.getText().trim();

        if (place.isEmpty() || reviewText.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Please enter a place name and write a review.");
            alert.showAndWait();
            return;
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION, "🎉 Thank you! Your review for '" + place + "' (" + selectedRating + " stars) has been submitted for verification.");
        alert.showAndWait();

        // Clear inputs
        placeField.clear();
        reviewArea.clear();
        previewImage.setImage(ImageUtil.createPlaceholder(260, 160));
        selectedImage = null;
        selectedRating = 5;
        updateStars();
    }
}