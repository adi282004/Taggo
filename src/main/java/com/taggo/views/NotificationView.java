package com.taggo.views;

import com.taggo.Main;
import com.taggo.controllers.SceneController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class NotificationView {

    public Scene getScene() {
        VBox notificationLayout = new VBox(20);
        notificationLayout.setPadding(new Insets(30));
        notificationLayout.setAlignment(Pos.TOP_CENTER);
        notificationLayout.setStyle("-fx-background-color: #F3EDE2;");

        Label title = new Label("🔔 Notifications & Alerts");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        title.setTextFill(Color.web("#3B5532"));

        ListView<String> notificationList = new ListView<>();
        notificationList.getItems().addAll(
                "🌟 New hidden spot added: Devkund Waterfall Trek Route!",
                "🚗 20% discount on Zoomcar rentals this weekend in Pune.",
                "🌧️ Weather Alert: Heavy rains in Tamhini Ghat. Drive safely!",
                "👥 15 new reviews added for Baner Hill and Vetal Tekdi.",
                "🎉 Welcome to TagGo Explorer Community!"
        );
        notificationList.setStyle("-fx-background-color: white; -fx-border-color: #BDC9A9; -fx-font-size: 14px;");

        Button backButton = new Button("← Back to Home");
        backButton.setStyle("-fx-background-color: #3B5532; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-padding: 10 20; -fx-background-radius: 8;");
        backButton.setOnAction(e -> {
            if (SceneController.getHomeScene() != null) {
                Main.changeScene(SceneController.getHomeScene());
            } else {
                Main.changeScene(new HomeView().getScene());
            }
        });

        notificationLayout.getChildren().addAll(title, notificationList, backButton);

        return new Scene(notificationLayout, 800, 600);
    }
}
