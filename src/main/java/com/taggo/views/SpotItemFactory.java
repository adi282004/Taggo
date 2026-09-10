package com.taggo.views;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import com.taggo.controllers.SpotsController;

public class SpotItemFactory {

    public static HBox create(String id, String name, String location, String description, String imageUrl, Runnable refreshCallback) {
        ImageView imageView = ImageUtil.createImageView(imageUrl, 120, 80, true);
        imageView.setStyle("-fx-border-color: #BDC9A9; -fx-border-width: 1; -fx-border-radius: 6;");

        VBox details = new VBox(4);
        Label nameLbl = new Label("📍 " + name + " (" + location + ")");
        nameLbl.setStyle("-fx-text-fill: #3B5532; -fx-font-weight: bold; -fx-font-size: 15px;");
        Label descLbl = new Label(description);
        descLbl.setStyle("-fx-text-fill: #5E6D50; -fx-font-size: 12px;");
        descLbl.setWrapText(true);
        descLbl.setMaxWidth(550);

        details.getChildren().addAll(nameLbl, descLbl);

        Button deleteBtn = new Button("🗑 Delete");
        deleteBtn.setStyle("-fx-background-color: #E74C3C; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 6 12;");
        deleteBtn.setOnAction(e -> {
            try {
                SpotsController.deleteSpot(id);
                if (refreshCallback != null) {
                    refreshCallback.run();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox item = new HBox(15, imageView, details, spacer, deleteBtn);
        item.setPadding(new Insets(10));
        item.setAlignment(Pos.CENTER_LEFT);
        item.setStyle("-fx-background-color: #E1D6BC; -fx-background-radius: 10px; -fx-border-color: #BDC9A9;");
        return item;
    }
}
