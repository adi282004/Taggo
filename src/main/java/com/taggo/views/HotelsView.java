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

public class HotelsView extends VBox {

    private WebView webView;

    public HotelsView() {
        setPadding(new Insets(15));
        setSpacing(15);
        setAlignment(Pos.TOP_CENTER);
        setStyle("-fx-background-color: #F3EDE2;");

        // Title
        Label title = new Label("🏨 Book Your Stay: Hotels, Resorts & Homestays in Pune");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        title.setStyle("-fx-text-fill: #3B5532;");

        // Booking site buttons
        HBox buttonBar = new HBox(12);
        buttonBar.setAlignment(Pos.CENTER);
        buttonBar.setPadding(new Insets(5));

        Button bookingBtn = createBookingButton("Booking.com", "#198754", "https://www.booking.com/city/in/pune.html");
        Button mmtBtn = createBookingButton("MakeMyTrip Hotels", "#D63384", "https://www.makemytrip.com/hotels/pune-hotels.html");
        Button goibiboBtn = createBookingButton("Goibibo Stays", "#6C63FF", "https://www.goibibo.com/hotels/hotels-in-pune-ct/");
        Button agodaBtn = createBookingButton("Agoda Resorts", "#FF914D", "https://www.agoda.com/city/pune-in.html");

        buttonBar.getChildren().addAll(bookingBtn, mmtBtn, goibiboBtn, agodaBtn);

        // WebView
        webView = new WebView();
        webView.setPrefSize(1000, 520);
        VBox.setVgrow(webView, Priority.ALWAYS);

        loadWebsite("https://www.booking.com/city/in/pune.html");

        getChildren().addAll(title, buttonBar, webView);
    }

    private Button createBookingButton(String name, String color, String url) {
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
            System.err.println("Failed to load hotel website: " + url + " - " + e.getMessage());
        }
    }
}
