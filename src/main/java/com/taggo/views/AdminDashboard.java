package com.taggo.views;

import java.io.File;
import java.util.List;
import java.util.Map;

import com.taggo.Main;
import com.taggo.controllers.SceneController;
import com.taggo.controllers.SpotsController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;

public class AdminDashboard {

    // Color Constants
    private static final String BACKGROUND_COLOR = "#F3EDE2";
    private static final String PRIMARY_TEXT_COLOR = "#3B5532";
    private static final String ACCENT_GREEN = "#748E63";
    private static final String SEARCH_BAR_COLOR = "#E1D6BC";
    private static final String ICONS_OUTLINE = "#5E6D50";
    private static final String BUTTON_HOVER = "#D9D4C1";
    private static final String IMAGE_BORDERS = "#BDC9A9";

    private VBox contentArea;

    public Scene getAdminDashboardScene() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: " + BACKGROUND_COLOR + ";");

        // Sidebar
        VBox sidebar = new VBox(15);
        sidebar.setPadding(new Insets(20));
        sidebar.setPrefWidth(220);
        sidebar.setStyle("-fx-background-color: " + PRIMARY_TEXT_COLOR + ";");

        Label appName = new Label("TagGo Admin");
        appName.setStyle("-fx-text-fill: white; -fx-font-size: 20px; -fx-font-weight: bold;");

        Button homeBtn = createNavButton("📊 Dashboard Home");
        Button manageSpotsBtn = createNavButton("📍 Manage Spots");
        Button reviewsBtn = createNavButton("⭐ Reviews");
        Button settingsBtn = createNavButton("⚙️ Settings");
        Button userViewBtn = createNavButton("🌐 Switch to User View");
        Button logoutBtn = createNavButton("🚪 Logout");

        sidebar.getChildren().addAll(appName, new Separator(), homeBtn, manageSpotsBtn, reviewsBtn, settingsBtn, userViewBtn, logoutBtn);

        // Content Area
        contentArea = new VBox(20);
        contentArea.setPadding(new Insets(25));
        contentArea.setStyle("-fx-background-color: " + BACKGROUND_COLOR + ";");

        // Button Actions
        homeBtn.setOnAction(e -> showHome());
        manageSpotsBtn.setOnAction(e -> showManageSpots());
        reviewsBtn.setOnAction(e -> showReviews());
        settingsBtn.setOnAction(e -> showSettings());
        userViewBtn.setOnAction(e -> {
            HomeView home = new HomeView();
            SceneController.setHomeScene(home.getScene());
            Main.changeScene(SceneController.getHomeScene());
        });
        logoutBtn.setOnAction(e -> {
            if (SceneController.getLoginScene() != null) {
                Main.changeScene(SceneController.getLoginScene());
            } else {
                Main.changeScene(new LoginView().getScene());
            }
        });

        // Load Home page initially
        showHome();

        root.setLeft(sidebar);
        root.setCenter(new ScrollPane(contentArea));

        return new Scene(root, 1300, 780);
    }

    private Button createNavButton(String text) {
        Button btn = new Button(text);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setAlignment(Pos.CENTER_LEFT);
        btn.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 10 12;");

        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: " + ACCENT_GREEN + "; -fx-text-fill: white; -fx-font-size: 14px; -fx-background-radius: 6; -fx-padding: 10 12;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 10 12;"));

        return btn;
    }

    // ----------------------- HOME PAGE --------------------------
    private void showHome() {
        contentArea.getChildren().clear();

        Label welcome = new Label("Admin Dashboard Overview");
        welcome.setStyle("-fx-text-fill: " + PRIMARY_TEXT_COLOR + "; -fx-font-size: 24px; -fx-font-weight: bold;");

        HBox statsBox = new HBox(20);
        statsBox.setPadding(new Insets(10, 0, 10, 0));

        statsBox.getChildren().addAll(
                createStatCard("Total Hidden Gems", "20"),
                createStatCard("Pending Reviews", "4"),
                createStatCard("Registered Users", "15"),
                createStatCard("Active Bookings", "8")
        );

        HBox actionButtons = new HBox(15);
        Button addSpot = new Button("➕ Add New Spot");
        Button viewSpots = new Button("📂 Manage All Spots");

        stylePrimaryButton(addSpot);
        styleSecondaryButton(viewSpots);

        addSpot.setOnAction(e -> showManageSpots());
        viewSpots.setOnAction(e -> showManageSpots());

        actionButtons.getChildren().addAll(addSpot, viewSpots);

        Label recent = new Label("Recent User Reviews");
        recent.setStyle("-fx-text-fill: " + PRIMARY_TEXT_COLOR + "; -fx-font-size: 18px; -fx-font-weight: bold;");

        VBox reviewsList = new VBox(10,
                createReview("Rahul S.", "Tamhini Ghat", "Incredible scenic valley during rainy season. Waterfalls everywhere!"),
                createReview("Pooja K.", "Pataleshwar Caves", "Historic rock cut cave right inside Shivaji Nagar, peaceful ambiance."),
                createReview("Aditya Y.", "Tikona Fort", "Great morning trek with stunning view of Pawna lake.")
        );

        contentArea.getChildren().addAll(welcome, statsBox, actionButtons, recent, reviewsList);
    }

    private VBox createStatCard(String label, String count) {
        Label number = new Label(count);
        number.setStyle("-fx-text-fill: " + PRIMARY_TEXT_COLOR + "; -fx-font-size: 24px; -fx-font-weight: bold;");
        Label title = new Label(label);
        title.setStyle("-fx-text-fill: " + ICONS_OUTLINE + "; -fx-font-size: 13px;");
        VBox box = new VBox(5, number, title);
        box.setPadding(new Insets(15));
        box.setStyle("-fx-background-color: " + SEARCH_BAR_COLOR + "; -fx-background-radius: 10px; -fx-border-color: " + IMAGE_BORDERS + "; -fx-border-radius: 10px;");
        box.setPrefWidth(160);
        return box;
    }

    private VBox createReview(String user, String spot, String text) {
        Label userLabel = new Label("👤 " + user + " · " + spot);
        userLabel.setStyle("-fx-text-fill: " + PRIMARY_TEXT_COLOR + "; -fx-font-weight: bold;");
        Label reviewText = new Label(text);
        reviewText.setStyle("-fx-text-fill: " + ICONS_OUTLINE + ";");

        VBox reviewBox = new VBox(4, userLabel, reviewText);
        reviewBox.setPadding(new Insets(10));
        reviewBox.setStyle("-fx-background-color: " + SEARCH_BAR_COLOR + "; -fx-background-radius: 8px; -fx-border-color: " + IMAGE_BORDERS + ";");
        return reviewBox;
    }

    // ----------------------- MANAGE SPOTS --------------------------
    private void showManageSpots() {
        contentArea.getChildren().clear();

        Label title = new Label("Manage Hidden Gems & Spots");
        title.setStyle("-fx-text-fill: " + PRIMARY_TEXT_COLOR + "; -fx-font-size: 22px; -fx-font-weight: bold;");

        VBox spotsList = new VBox(12);
        spotsList.setPadding(new Insets(10, 0, 0, 0));

        // Load spots from SpotsController
        refreshSpotsList(spotsList);

        Button addSpotBtn = new Button("➕ Add New Spot");
        stylePrimaryButton(addSpotBtn);
        addSpotBtn.setOnAction(e -> {
            Dialog<ButtonType> dialog = new Dialog<>();
            dialog.setTitle("Add New Hidden Gem");
            dialog.getDialogPane().setStyle("-fx-background-color: " + BACKGROUND_COLOR + ";");

            VBox form = new VBox(10);
            form.setPadding(new Insets(20));

            ImageView imageView = new ImageView(ImageUtil.createPlaceholder(260, 140));
            imageView.setFitHeight(140);
            imageView.setFitWidth(260);
            imageView.setPreserveRatio(true);

            Button uploadImageBtn = new Button("Choose Spot Photo");
            styleSecondaryButton(uploadImageBtn);
            final String[] imagePath = {"Assets/Gems/Baner Hill.jpg"};

            uploadImageBtn.setOnAction(ev -> {
                FileChooser fileChooser = new FileChooser();
                fileChooser.setTitle("Choose Spot Image");
                fileChooser.getExtensionFilters().addAll(
                        new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg")
                );

                File selectedFile = fileChooser.showOpenDialog(dialog.getDialogPane().getScene().getWindow());
                if (selectedFile != null) {
                    imagePath[0] = selectedFile.toURI().toString();
                    imageView.setImage(new Image(imagePath[0]));
                }
            });

            TextField nameField = createFormField("Enter spot name (e.g., Lavasa Hills)");
            TextField locTextField = createFormField("Enter location (e.g., Pune)");
            TextArea descArea = createFormTextArea("Enter description...");

            form.getChildren().addAll(
                    new Label("Photo:"), uploadImageBtn, imageView,
                    new Label("Spot Name:"), nameField,
                    new Label("Location:"), locTextField,
                    new Label("Description:"), descArea
            );

            dialog.getDialogPane().setContent(form);
            dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

            dialog.showAndWait().ifPresent(response -> {
                if (response == ButtonType.OK) {
                    String name = nameField.getText().trim();
                    String loc = locTextField.getText().trim();
                    String desc = descArea.getText().trim();
                    String url = imagePath[0];

                    if (!name.isEmpty() && !desc.isEmpty()) {
                        try {
                            SpotsController.storeSpots(name, loc, desc, url);
                            refreshSpotsList(spotsList);
                        } catch (Exception e1) {
                            e1.printStackTrace();
                        }
                    }
                }
            });
        });

        contentArea.getChildren().addAll(title, addSpotBtn, spotsList);
    }

    private void refreshSpotsList(VBox spotsList) {
        spotsList.getChildren().clear();
        try {
            List<Map<String, Object>> list = SpotsController.getAllSpotsWithId();
            for (Map<String, Object> spot : list) {
                String id = (String) spot.getOrDefault("id", "");
                String name = (String) spot.getOrDefault("name", "Spot");
                String location = (String) spot.getOrDefault("location", "Pune");
                String description = (String) spot.getOrDefault("description", "");
                String imageUrl = (String) spot.getOrDefault("imageUrl", "Assets/Gems/" + name + ".jpg");

                spotsList.getChildren().add(createSpotItem(id, name, location, description, imageUrl, () -> refreshSpotsList(spotsList)));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private HBox createSpotItem(String id, String name, String location, String description, String imageUrl, Runnable refreshCallback) {
        ImageView imageView = ImageUtil.createImageView(imageUrl, 120, 80, true);
        imageView.setStyle("-fx-border-color: " + IMAGE_BORDERS + "; -fx-border-width: 1; -fx-border-radius: 6;");

        VBox details = new VBox(4);
        Label nameLbl = new Label("📍 " + name + " (" + location + ")");
        nameLbl.setStyle("-fx-text-fill: " + PRIMARY_TEXT_COLOR + "; -fx-font-weight: bold; -fx-font-size: 15px;");
        Label descLbl = new Label(description);
        descLbl.setStyle("-fx-text-fill: " + ICONS_OUTLINE + "; -fx-font-size: 12px;");
        descLbl.setWrapText(true);
        descLbl.setMaxWidth(550);

        details.getChildren().addAll(nameLbl, descLbl);

        Button deleteBtn = new Button("🗑 Delete");
        styleDangerButton(deleteBtn);
        deleteBtn.setOnAction(e -> {
            try {
                SpotsController.deleteSpot(id);
                refreshCallback.run();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox item = new HBox(15, imageView, details, spacer, deleteBtn);
        item.setPadding(new Insets(10));
        item.setAlignment(Pos.CENTER_LEFT);
        item.setStyle("-fx-background-color: " + SEARCH_BAR_COLOR + "; -fx-background-radius: 10px; -fx-border-color: " + IMAGE_BORDERS + ";");
        return item;
    }

    private void showReviews() {
        contentArea.getChildren().clear();

        Label title = new Label("Manage User Reviews");
        title.setStyle("-fx-text-fill: " + PRIMARY_TEXT_COLOR + "; -fx-font-size: 22px; -fx-font-weight: bold;");

        Label pendingLabel = new Label("Pending Verification");
        pendingLabel.setStyle("-fx-text-fill: " + PRIMARY_TEXT_COLOR + "; -fx-font-size: 16px; -fx-font-weight: bold;");

        VBox pendingReviewsBox = new VBox(10);
        pendingReviewsBox.setPadding(new Insets(10));
        pendingReviewsBox.setStyle("-fx-background-color: " + SEARCH_BAR_COLOR + "; -fx-background-radius: 10px; -fx-border-color: " + IMAGE_BORDERS + ";");

        pendingReviewsBox.getChildren().addAll(
                createPendingReview("Aarav", "Devkund Waterfall", "Lovely place, crystal clear waters. Highly recommend!"),
                createPendingReview("Neha", "Pashan Lake", "Very calm sunset walk, peacocks and birds spotted."),
                createPendingReview("Ravi", "Torna Fort", "Challenging trek but magnificent views of the clouds.")
        );

        contentArea.getChildren().addAll(title, pendingLabel, pendingReviewsBox);
    }

    private HBox createPendingReview(String user, String spot, String reviewText) {
        Label userLabel = new Label(user + " · " + spot);
        userLabel.setStyle("-fx-text-fill: " + PRIMARY_TEXT_COLOR + "; -fx-font-weight: bold;");

        Label textLabel = new Label(reviewText);
        textLabel.setStyle("-fx-text-fill: " + ICONS_OUTLINE + ";");

        Button acceptBtn = new Button("✓ Accept");
        styleSuccessButton(acceptBtn);

        Button declineBtn = new Button("✕ Decline");
        styleDangerButton(declineBtn);

        VBox reviewDetails = new VBox(3, userLabel, textLabel);
        HBox buttonRow = new HBox(8, acceptBtn, declineBtn);

        acceptBtn.setOnAction(e -> reviewDetails.getChildren().add(new Label("✅ Verified")));
        declineBtn.setOnAction(e -> reviewDetails.getChildren().add(new Label("❌ Declined")));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox row = new HBox(15, reviewDetails, spacer, buttonRow);
        row.setPadding(new Insets(8));
        row.setStyle("-fx-background-color: white; -fx-padding: 10; -fx-background-radius: 8px;");
        return row;
    }

    private void showSettings() {
        contentArea.getChildren().clear();

        Label title = new Label("Admin Settings");
        title.setStyle("-fx-text-fill: " + PRIMARY_TEXT_COLOR + "; -fx-font-size: 22px; -fx-font-weight: bold;");

        Label profileLabel = new Label("Admin Credentials");
        profileLabel.setStyle("-fx-text-fill: " + PRIMARY_TEXT_COLOR + "; -fx-font-size: 16px; -fx-font-weight: bold;");

        TextField emailField = createFormField("admin@taggo.com");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("New Admin Password");
        passwordField.setStyle("-fx-background-color: white; -fx-text-fill: " + PRIMARY_TEXT_COLOR + "; -fx-font-size: 14px; -fx-padding: 8;");
        passwordField.setPrefWidth(220);

        Button changePasswordBtn = new Button("Update Password");
        styleSecondaryButton(changePasswordBtn);
        changePasswordBtn.setOnAction(e -> {
            Alert a = new Alert(Alert.AlertType.INFORMATION, "Admin password updated successfully.");
            a.showAndWait();
        });

        HBox passwordRow = new HBox(10, passwordField, changePasswordBtn);
        VBox profileSection = new VBox(10, profileLabel, emailField, passwordRow);
        profileSection.setPadding(new Insets(10, 0, 20, 0));

        contentArea.getChildren().addAll(title, profileSection);
    }

    private TextField createFormField(String prompt) {
        TextField field = new TextField();
        field.setPromptText(prompt);
        field.setStyle("-fx-background-color: white; -fx-text-fill: " + PRIMARY_TEXT_COLOR + "; -fx-font-size: 14px; -fx-padding: 8;");
        return field;
    }

    private TextArea createFormTextArea(String prompt) {
        TextArea area = new TextArea();
        area.setPromptText(prompt);
        area.setStyle("-fx-background-color: white; -fx-text-fill: " + PRIMARY_TEXT_COLOR + "; -fx-font-size: 14px;");
        area.setPrefRowCount(3);
        return area;
    }

    private void stylePrimaryButton(Button btn) {
        btn.setStyle("-fx-background-color: " + ACCENT_GREEN + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 8 16;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: " + ICONS_OUTLINE + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 8 16;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: " + ACCENT_GREEN + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 8 16;"));
    }

    private void styleSecondaryButton(Button btn) {
        btn.setStyle("-fx-background-color: " + SEARCH_BAR_COLOR + "; -fx-text-fill: " + PRIMARY_TEXT_COLOR + "; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 8 16;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: " + BUTTON_HOVER + "; -fx-text-fill: " + PRIMARY_TEXT_COLOR + "; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 8 16;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: " + SEARCH_BAR_COLOR + "; -fx-text-fill: " + PRIMARY_TEXT_COLOR + "; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 8 16;"));
    }

    private void styleSuccessButton(Button btn) {
        btn.setStyle("-fx-background-color: #27AE60; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 6 12;");
    }

    private void styleDangerButton(Button btn) {
        btn.setStyle("-fx-background-color: #E74C3C; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 6 12;");
    }
}