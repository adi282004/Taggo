package com.taggo.views;

import com.taggo.Model.MapModel;
import com.taggo.controllers.SceneController;
import javafx.animation.FadeTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

public class HomeView {

    private Scene scene;
    private VBox centerContent = new VBox(20);
    private BorderPane layout;
    private boolean darkMode = false;

    public Scene getScene() {
        layout = new BorderPane();

        VBox sidebar = createSidebar();
        centerContent.setAlignment(Pos.TOP_CENTER);
        centerContent.setPadding(new Insets(20));
        centerContent.setStyle("-fx-background-color: #F3EDE2;");

        layout.setLeft(sidebar);
        layout.setCenter(centerContent);

        // Show home section by default
        showHomeSection();

        scene = new Scene(layout, 1300, 780);
        return scene;
    }

    private VBox createSidebar() {
        VBox sidebar = new VBox(15);
        sidebar.setPadding(new Insets(20));
        sidebar.setStyle("-fx-background-color: #3B5532;");
        sidebar.setPrefWidth(240);
        sidebar.setAlignment(Pos.TOP_CENTER);

        // === Add Logo ===
        ImageView logoImageView = new ImageView();
        Image logo = ImageUtil.loadImage("Assets/Images/logo.png", 180, 70, true, true);
        logoImageView.setImage(logo);
        logoImageView.setFitWidth(180);
        logoImageView.setPreserveRatio(true);

        // === Buttons ===
        Button homeBtn = new Button("🏠 Home");
        Button hotelsBtn = new Button("🏨 Hotels");
        Button rentalsBtn = new Button("🚗 Rentals");
        Button uploadBtn = new Button("📄 Upload Review");
        Button profileBtn = new Button("👤 Profile");
        Button aiInfoBtn = new Button("🤖 AI Info (Gemini)");
        Button settingsBtn = new Button("⚙️ Settings");
        Button aboutBtn = new Button("ℹ️ About Us");

        Button[] buttons = {
                homeBtn, hotelsBtn, rentalsBtn, uploadBtn, profileBtn,
                aiInfoBtn, settingsBtn, aboutBtn
        };

        for (Button btn : buttons) {
            btn.setMaxWidth(Double.MAX_VALUE);
            styleButton(btn);
            addHoverAnimation(btn);
        }

        homeBtn.setOnAction(e -> showHomeSection());
        profileBtn.setOnAction(e -> centerContent.getChildren().setAll(new ProfileView()));
        hotelsBtn.setOnAction(e -> centerContent.getChildren().setAll(new HotelsView()));
        rentalsBtn.setOnAction(e -> centerContent.getChildren().setAll(new RentalsView()));
        uploadBtn.setOnAction(e -> centerContent.getChildren().setAll(new UploadView()));
        settingsBtn.setOnAction(e -> showSettingsSection());
        aboutBtn.setOnAction(e -> centerContent.getChildren().setAll(new Aboutus()));
        aiInfoBtn.setOnAction(e -> centerContent.getChildren().setAll(new AIInformationView()));

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        sidebar.getChildren().addAll(logoImageView, spacer);
        sidebar.getChildren().addAll(buttons);
        return sidebar;
    }

    private void showHomeSection() {
        VBox homeBox = new VBox(20);
        homeBox.setPadding(new Insets(20));
        homeBox.setAlignment(Pos.TOP_CENTER);
        homeBox.setStyle("-fx-background-color: " + (darkMode ? "#2e2e2e" : "#F3EDE2") + ";");

        Label title = new Label("Hidden Gems & Scenic Spots in Pune");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: " + (darkMode ? "#ffffff" : "#3B5532") + ";");

        Label message = new Label("Explore handpicked waterfalls, historic forts, lush hills, and peaceful retreats.");
        message.setStyle("-fx-font-size: 15px; -fx-text-fill: " + (darkMode ? "#cccccc" : "#5C5C5C") + ";");

        TilePane gemGrid = new TilePane();
        gemGrid.setHgap(20);
        gemGrid.setVgap(20);
        gemGrid.setPrefColumns(3);
        gemGrid.setPadding(new Insets(15));
        gemGrid.setAlignment(Pos.TOP_CENTER);

        String[] gemNames = {
                "Baner Hill", "Khadakwasla", "Vetal Tekdi", "Ramdara Temple", "Mulshi Dam",
                "Pashan Lake", "Pataleshwar Caves", "Taljai Hills", "Lavasa", "Baneshwar Temple",
                "Bopdev Ghat", "Nilkantheshwar Temple", "Parvati Hill", "Torna Fort", "Korigad Fort",
                "Pawna Lake", "Devkund Waterfall", "Rajgad Fort", "Tikona Fort", "Tamhini Ghat"
        };

        String[] gemDescriptions = {
                "A peaceful hill offering panoramic views of Pune city. Ideal for morning treks, sunset views, and birdwatching.",
                "Calm and scenic backwaters near the dam, perfect for evening walks and picnics. Offers boating and street food.",
                "Popular for morning treks and lush greenery, Vetal Tekdi is the highest point in Pune and offers panoramic views.",
                "A serene temple surrounded by a picturesque lake, gardens, and lush green fields for spiritual tranquility.",
                "Perfect picnic spot by calm dam waters. Surrounded by Sahyadri hills, famous for misty mornings and scenic views.",
                "Birdwatching and quiet lake walks make Pashan Lake a haven for nature lovers and sunset photography.",
                "An ancient 8th-century rock-cut cave temple in the heart of Pune showcasing historic monolithic architecture.",
                "A forested hill in the city with trails, temples, and abundant peacocks. Ideal for family outings.",
                "A modern hill station with lakeside promenades, boating, colorful architecture, and scenic mountain drives.",
                "A tranquil temple nestled in a dense forest reserve with natural springs, ideal for a quiet spiritual retreat.",
                "A scenic ghat with panoramic valley views and an ancient temple. Great for weekend rides and sunrise views.",
                "A hilltop temple featuring large mythological idols and 360-degree panoramic views of the Sahyadri ranges.",
                "An iconic historic hilltop in Pune with ancient temples and the Peshwa museum overlooking the city.",
                "The highest fort in Pune district, famous for thrilling treks, monsoon waterfalls, and rich Maratha history.",
                "A mist-covered hilltop fort near Lonavala with ponds, scenic walking paths, and easy trekking trails.",
                "A picturesque lake renowned for camping under stars, boating, and scenic reflections of the surrounding hills.",
                "A hidden paradise nestled in deep valleys, with crystal-clear waters and cascading natural pools.",
                "The royal capital of Chhatrapati Shivaji Maharaj with massive bastions, thrilling trails, and historical palaces.",
                "A distinctive triangular fort offering breath-taking views of Pawna Dam and surrounding Sahyadri peaks.",
                "A lush green valley famous for numerous waterfalls, dense forests, and misty road trips during monsoons."
        };

        for (int i = 0; i < gemNames.length; i++) {
            final int j = i;
            VBox card = new VBox(10);
            card.setPadding(new Insets(12));
            card.setStyle("-fx-background-color: " + (darkMode ? "#3a3a3a" : "#FAF3E0") + "; -fx-border-color: #BDC9A9; -fx-border-width: 1.5; -fx-border-radius: 12; -fx-background-radius: 12; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 8, 0, 0, 2);");
            card.setPrefSize(300, 310);
            card.setAlignment(Pos.TOP_CENTER);

            ImageView im = new ImageView();
            Image gemImg = ImageUtil.loadImage("Assets/Gems/" + gemNames[i] + ".jpg", 270, 140, false, true);
            im.setImage(gemImg);
            im.setFitWidth(270);
            im.setFitHeight(140);
            im.setPreserveRatio(false);

            Rectangle clip = new Rectangle(270, 140);
            clip.setArcWidth(12);
            clip.setArcHeight(12);
            im.setClip(clip);

            Label name = new Label(gemNames[i]);
            name.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: " + (darkMode ? "#ffffff" : "#3B5532") + ";");

            Label desc = new Label(gemDescriptions[i]);
            desc.setWrapText(true);
            desc.setStyle("-fx-font-size: 12px; -fx-text-fill: " + (darkMode ? "#dddddd" : "#4A4A4A") + ";");
            desc.setMaxWidth(270);

            Button exploreBtn = new Button("🧭 View on Map");
            exploreBtn.setStyle("-fx-background-color: #748E63; -fx-text-fill: white; -fx-font-size: 12px; -fx-background-radius: 6;");
            exploreBtn.setOnAction(e -> showMapView(gemNames[j]));

            card.getChildren().addAll(im, name, desc, exploreBtn);

            card.setOnMouseClicked(e -> showMapView(gemNames[j]));

            card.setOnMouseEntered(e -> {
                card.setStyle("-fx-background-color: " + (darkMode ? "#4a4a4a" : "#EDE5D1") + "; -fx-border-color: #748E63; -fx-border-width: 1.5; -fx-border-radius: 12; -fx-background-radius: 12; -fx-cursor: hand; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 12, 0, 0, 4);");
            });
            card.setOnMouseExited(e -> {
                card.setStyle("-fx-background-color: " + (darkMode ? "#3a3a3a" : "#FAF3E0") + "; -fx-border-color: #BDC9A9; -fx-border-width: 1.5; -fx-border-radius: 12; -fx-background-radius: 12; -fx-cursor: default; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 8, 0, 0, 2);");
            });

            gemGrid.getChildren().add(card);
        }

        ScrollPane scrollPane = new ScrollPane(gemGrid);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-background: transparent;");

        homeBox.getChildren().addAll(title, message, scrollPane);
        applyFadeTransition(homeBox);
        centerContent.getChildren().setAll(homeBox);
    }

    private void showMapView(String loc) {
        MapView mapView = new MapView(loc);
        centerContent.getChildren().setAll(mapView);
    }

    private void showSettingsSection() {
        VBox settingsBox = new VBox(20);
        settingsBox.setPadding(new Insets(30));
        settingsBox.setAlignment(Pos.TOP_LEFT);
        settingsBox.setStyle("-fx-background-color: " + (darkMode ? "#2e2e2e" : "#F3EDE2") + ";");

        Label title = new Label("Application Settings");
        title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: " + (darkMode ? "#ffffff" : "#3B5532") + ";");

        ComboBox<String> languageCombo = new ComboBox<>();
        languageCombo.getItems().addAll("English", "Marathi", "Hindi");
        languageCombo.setValue("English");
        languageCombo.setStyle("-fx-background-color: #D9D4C1; -fx-font-size: 14px;");

        CheckBox darkModeToggle = new CheckBox("🌙 Enable Dark Mode");
        darkModeToggle.setSelected(darkMode);
        darkModeToggle.setStyle("-fx-font-size: 14px; -fx-text-fill: " + (darkMode ? "#ffffff" : "#3B5532") + ";");
        darkModeToggle.setOnAction(e -> toggleTheme(darkModeToggle.isSelected()));

        CheckBox locationPermission = new CheckBox("📍 Allow Location Access");
        locationPermission.setSelected(true);
        locationPermission.setStyle("-fx-font-size: 14px; -fx-text-fill: " + (darkMode ? "#ffffff" : "#3B5532") + ";");

        Button logoutBtn = new Button("🚪 Logout");
        logoutBtn.setStyle("-fx-background-color: #C0392B; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 10 20;");
        logoutBtn.setOnAction(e -> {
            if (SceneController.getLoginScene() != null) {
                SceneController.changeScene(SceneController.getLoginScene());
            } else {
                SceneController.changeScene(new LoginView().getScene());
            }
        });

        settingsBox.getChildren().addAll(
                title,
                new Label("Language:"),
                languageCombo,
                darkModeToggle,
                locationPermission,
                new Separator(),
                logoutBtn
        );

        applyFadeTransition(settingsBox);
        centerContent.getChildren().setAll(settingsBox);
    }

    private void toggleTheme(boolean enableDark) {
        darkMode = enableDark;
        if (layout != null) {
            layout.setStyle(enableDark ? "-fx-background-color: #1c1c1c;" : "-fx-background-color: #F3EDE2;");
        }
        if (centerContent != null) {
            centerContent.setStyle(enableDark ? "-fx-background-color: #2e2e2e;" : "-fx-background-color: #F3EDE2;");
        }
        showHomeSection();
    }

    private void styleButton(Button button) {
        button.setStyle("-fx-background-color: #6B8E23; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-family: 'Segoe UI'; -fx-font-weight: bold; -fx-background-radius: 8; -fx-alignment: BASELINE_LEFT;");
        button.setPadding(new Insets(10, 15, 10, 15));
    }

    private void addHoverAnimation(Button button) {
        button.setOnMouseEntered(e -> button.setStyle("-fx-background-color: #556B2F; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-family: 'Segoe UI'; -fx-font-weight: bold; -fx-background-radius: 8; -fx-alignment: BASELINE_LEFT;"));
        button.setOnMouseExited(e -> button.setStyle("-fx-background-color: #6B8E23; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-family: 'Segoe UI'; -fx-font-weight: bold; -fx-background-radius: 8; -fx-alignment: BASELINE_LEFT;"));
    }

    private void applyFadeTransition(Region node) {
        FadeTransition ft = new FadeTransition(Duration.millis(350), node);
        ft.setFromValue(0.0);
        ft.setToValue(1.0);
        ft.play();
    }
}
