package com.taggo.views;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;

import java.awt.Desktop;
import java.net.URI;

public class Aboutus extends ScrollPane {

    public Aboutus() {
        VBox root = new VBox(25);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(25));
        root.setStyle("-fx-background-color: #F3EDE2;");

        // Header / Logo
        HBox logoBox = new HBox();
        logoBox.setAlignment(Pos.CENTER);
        logoBox.setPadding(new Insets(10));
        ImageView logo = ImageUtil.createImageView("Assets/Images/core2web.jpg", 140, 60, true);
        logoBox.getChildren().add(logo);

        // Mentor Section
        VBox mentorSection = new VBox(12);
        mentorSection.setAlignment(Pos.CENTER);
        mentorSection.setMaxWidth(800);

        ImageView mentorImg = ImageUtil.createImageView("Assets/Images/Sashi sir.jpeg", 160, 160, true);
        mentorImg.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 10, 0.2, 0, 3);");

        Label mentorName = new Label("Prof. Shashi Sir");
        mentorName.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        mentorName.setTextFill(Color.web("#3B5532"));

        Label mentorDesc = new Label(
                "This platform is built under the visionary mentorship of Core2Web and our esteemed guide, Prof. Shashi Sir & Team.\n\n" +
                        "Through his support and guidance, we turned our ideas into a meaningful reality.\n" +
                        "His passion for teaching shaped our mission, passion, and engineering standards."
        );
        mentorDesc.setWrapText(true);
        mentorDesc.setTextFill(Color.web("#2c3e50"));
        mentorDesc.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 14));
        mentorDesc.setStyle("-fx-text-alignment: center;");

        mentorSection.getChildren().addAll(mentorImg, mentorName, mentorDesc);

        // Team Cards Header
        Label teamTitle = new Label("Meet the TagGo Team");
        teamTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        teamTitle.setTextFill(Color.web("#3B5532"));

        // Team Cards
        FlowPane teamPane = new FlowPane();
        teamPane.setHgap(20);
        teamPane.setVgap(20);
        teamPane.setAlignment(Pos.CENTER);
        teamPane.setPadding(new Insets(10));
        teamPane.setPrefWrapLength(900);

        teamPane.getChildren().addAll(
                createTeamCard("Assets/Images/Aditya.jpeg", "Aditya Yesekar", "UI/UX & Backend", "#D63384",
                        "https://www.linkedin.com/in/aditya-yesekar-617083321"),

                createTeamCard("Assets/Images/purva.jpeg", "Purva Bachate", "UI/UX Designer", "#6C63FF",
                        "https://www.linkedin.com/in/purva-bachate-3b3080321"),

                createTeamCard("Assets/Images/hemangi.png", "Hemangi Pagare", "Backend Developer", "#198754",
                        ""),

                createTeamCard("Assets/Images/Sharvil.jpeg", "Sharvil Pawar", "Frontend Developer", "#0DCAF0",
                        "")
        );

        // Mission and Contact
        VBox missionBox = new VBox(10);
        missionBox.setAlignment(Pos.CENTER);
        missionBox.setPadding(new Insets(20));

        Label missionTitle = new Label("🌍 Our Mission:\nTo uncover and share hidden gems across Pune by combining creativity, technology, and community.");
        missionTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 15));
        missionTitle.setTextFill(Color.web("#3B5532"));
        missionTitle.setWrapText(true);
        missionTitle.setMaxWidth(800);
        missionTitle.setStyle("-fx-text-alignment: center;");

        Label contactLabel = new Label("📬 Contact: taggoteam@email.com");
        contactLabel.setFont(Font.font("Segoe UI", FontPosture.ITALIC, 13));
        contactLabel.setTextFill(Color.web("#555555"));

        missionBox.getChildren().addAll(missionTitle, contactLabel);

        // Combine all
        root.getChildren().addAll(logoBox, mentorSection, teamTitle, teamPane, missionBox);
        setContent(root);
        setFitToWidth(true);
        setStyle("-fx-background-color: transparent; -fx-background: transparent;");
    }

    private VBox createTeamCard(String imgPath, String name, String role, String roleColor, String linkedinUrl) {
        ImageView profilePic = ImageUtil.createImageView(imgPath, 110, 110, true);

        Label nameLabel = new Label(name);
        nameLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        nameLabel.setTextFill(Color.web("#3B5532"));

        Label roleLabel = new Label(role);
        roleLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        roleLabel.setStyle("-fx-text-fill: " + roleColor + ";");

        Button linkedinBtn = new Button("LinkedIn");
        linkedinBtn.setCursor(Cursor.HAND);
        linkedinBtn.setStyle("-fx-background-color: #748E63; -fx-text-fill: white; -fx-background-radius: 6; -fx-font-size: 11px;");

        if (linkedinUrl != null && !linkedinUrl.isEmpty()) {
            linkedinBtn.setOnAction(e -> {
                try {
                    Desktop.getDesktop().browse(new URI(linkedinUrl));
                } catch (Exception ex) {
                    System.err.println("Could not open link: " + ex.getMessage());
                }
            });
        } else {
            linkedinBtn.setDisable(true);
        }

        VBox card = new VBox(8, profilePic, nameLabel, roleLabel, linkedinBtn);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(15));
        card.setStyle("-fx-background-color: #E1D6BC; -fx-border-color: #BDC9A9; -fx-border-width: 1.5; -fx-background-radius: 12; -fx-border-radius: 12; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.06), 6, 0, 0, 2);");
        card.setPrefWidth(190);

        return card;
    }
}
