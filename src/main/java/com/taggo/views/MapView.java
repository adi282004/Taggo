package com.taggo.views;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;

public class MapView extends VBox {

    private WebView webView;
    private TextField searchField;
    private String currentLocation = "Pune";

    public MapView() {
        this("Pune");
    }

    public MapView(String loc) {
        if (loc != null && !loc.trim().isEmpty()) {
            this.currentLocation = loc.trim();
        }

        setPadding(new Insets(15));
        setSpacing(15);
        setAlignment(Pos.TOP_CENTER);
        setStyle("-fx-background-color: #F3EDE2;");

        // Title
        Label title = new Label("Explore Nearby with Google Maps: " + this.currentLocation);
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        title.setStyle("-fx-text-fill: #3B5532;");

        // Search Bar
        HBox searchBar = new HBox(10);
        searchBar.setAlignment(Pos.CENTER);

        searchField = new TextField();
        searchField.setText(this.currentLocation);
        searchField.setPromptText("Enter location, spot, or landmark...");
        searchField.setPrefWidth(450);
        searchField.setStyle("-fx-background-color: white; -fx-background-radius: 8; -fx-padding: 10; -fx-font-size: 14px; -fx-border-color: #BDC9A9; -fx-border-radius: 8;");

        Button searchBtn = new Button("🔍 Search");
        searchBtn.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        searchBtn.setStyle("-fx-background-color: #3B5532; -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 10 20;");
        searchBtn.setCursor(Cursor.HAND);

        searchBtn.setOnAction(e -> {
            String query = searchField.getText().trim();
            if (!query.isEmpty()) {
                currentLocation = query;
                title.setText("Explore Nearby with Google Maps: " + currentLocation);
                loadMap("https://www.google.com/maps/search/" + query.replace(" ", "+"));
            }
        });

        searchField.setOnAction(e -> searchBtn.fire());
        searchBar.getChildren().addAll(searchField, searchBtn);

        // Map Category Buttons
        FlowPane buttonBar = new FlowPane(10, 10);
        buttonBar.setAlignment(Pos.CENTER);
        buttonBar.setPadding(new Insets(5));

        buttonBar.getChildren().addAll(
                createMapButton("🗺 Hidden Gems", "#8A2BE2", "hidden+gems+near+" + currentLocation.replace(" ", "+")),
                createMapButton("🍽 Restaurants", "#D63384", "restaurants+near+" + currentLocation.replace(" ", "+")),
                createMapButton("☕ Cafés", "#FF914D", "cafes+near+" + currentLocation.replace(" ", "+")),
                createMapButton("🛕 Temples", "#DAA520", "temples+near+" + currentLocation.replace(" ", "+")),
                createMapButton("🏰 Forts", "#228B22", "forts+near+" + currentLocation.replace(" ", "+")),
                createMapButton("🏛 Historical", "#A0522D", "historical+places+near+" + currentLocation.replace(" ", "+")),
                createMapButton("💦 Waterfalls", "#1E90FF", "waterfalls+near+" + currentLocation.replace(" ", "+")),
                createMapButton("🌮 Street Food", "#FF4500", "street+food+near+" + currentLocation.replace(" ", "+")),
                createMapButton("🏨 Hotels", "#198754", "hotels+near+" + currentLocation.replace(" ", "+"))
        );

        // WebView
        webView = new WebView();
        webView.setPrefSize(1000, 500);
        VBox.setVgrow(webView, Priority.ALWAYS);

        loadMap("https://www.google.com/maps/search/" + this.currentLocation.replace(" ", "+") + "+Pune");

        getChildren().addAll(title, searchBar, buttonBar, webView);
    }

    private Button createMapButton(String name, String color, String searchQuery) {
        Button btn = new Button(name);
        btn.setFont(Font.font("Arial", FontWeight.MEDIUM, 13));
        btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 6 12;");
        btn.setCursor(Cursor.HAND);

        btn.setOnMouseEntered(e ->
                btn.setStyle("-fx-background-color: derive(" + color + ", 20%); -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 6 12;")
        );
        btn.setOnMouseExited(e ->
                btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 6 12;")
        );

        btn.setOnAction(e -> loadMap("https://www.google.com/maps/search/" + searchQuery));
        return btn;
    }

    private void loadMap(String url) {
        try {
            WebEngine engine = webView.getEngine();
            engine.setUserAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
            engine.load(url);
        } catch (Exception e) {
            System.err.println("Failed to load map url: " + url + " - " + e.getMessage());
        }
    }
}