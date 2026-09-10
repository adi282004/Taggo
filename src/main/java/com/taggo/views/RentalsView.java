package com.taggo.views;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;

public class RentalsView extends VBox {

    private WebView webView;

    public RentalsView() {
        setPadding(new Insets(15));
        setSpacing(15);
        setAlignment(Pos.TOP_CENTER);
        setStyle("-fx-background-color: #F3EDE2;");

        // Title
        Label title = new Label("🚗 Rent Bikes, Scooters & Self-Drive Cars in Pune");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        title.setStyle("-fx-text-fill: #3B5532;");

        // Rental buttons
        HBox buttonBar = new HBox(12);
        buttonBar.setAlignment(Pos.CENTER);
        buttonBar.setPadding(new Insets(5));

        Button zoomcarBtn = createRentalButton("Zoomcar (Cars)", "#198754", "https://www.zoomcar.com/in/pune");
        Button royalBtn = createRentalButton("Royal Brothers (Bikes)", "#6C63FF", "https://www.royalbrothers.com/pune/bike-rentals");
        Button revvBtn = createRentalButton("Revv (Self-Drive)", "#D63384", "https://www.revv.co.in/car-rental/pune");
        Button bounceBtn = createRentalButton("Bounce EV", "#FF914D", "https://www.bounceinfinity.com");

        buttonBar.getChildren().addAll(zoomcarBtn, royalBtn, revvBtn, bounceBtn);

        // WebView
        webView = new WebView();
        webView.setPrefSize(1000, 520);
        VBox.setVgrow(webView, Priority.ALWAYS);

        loadWebsite("https://www.zoomcar.com/in/pune");

        getChildren().addAll(title, buttonBar, webView);
    }

    private Button createRentalButton(String name, String color, String url) {
        Button btn = new Button(name);
        btn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));
        btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 8 16;");
        btn.setCursor(Cursor.HAND);
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: derive(" + color + ", 20%); -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 8 16;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 8 16;"));

        btn.setOnAction(e -> loadWebsite(url));
        return btn;
    }

    private void loadWebsite(String url) {
        try {
            WebEngine engine = webView.getEngine();
            engine.setUserAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
            engine.load(url);
        } catch (Exception e) {
            System.err.println("Failed to load rental website: " + url + " - " + e.getMessage());
        }
    }
}
