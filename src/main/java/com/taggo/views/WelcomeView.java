package com.taggo.views;

import com.taggo.controllers.SceneController;
import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class WelcomeView {

    private static final String WELCOME_TEXT = "Welcome to TagGo....";
    private int charIndex = 0;

    public void start(Stage primaryStage) {
        // Background Image
        Image bgImage = ImageUtil.loadImage("Assets/Images/welcome.jpg", 1300, 800, false, true);
        ImageView bgImageView = new ImageView(bgImage);
        bgImageView.setFitWidth(1300);
        bgImageView.setFitHeight(800);
        bgImageView.setPreserveRatio(false);

        // Logo Image
        Image logo = ImageUtil.loadImage("Assets/Images/logo.jpeg", 200, 200, true, true);
        ImageView logoView = new ImageView(logo);
        logoView.setFitWidth(200);
        logoView.setPreserveRatio(true);
        logoView.setStyle("-fx-effect: dropshadow(three-pass-box, #BDC9A9, 10, 0.5, 0, 0);");

        // Typewriter Text
        Text typewriterText = new Text();
        typewriterText.setFont(Font.font("Verdana", FontWeight.BOLD, FontPosture.ITALIC, 40));
        typewriterText.setFill(Color.web("#3B5532"));

        VBox content = new VBox(20, logoView, typewriterText);
        content.setAlignment(Pos.CENTER);
        content.setMaxSize(700, 400);
        content.setStyle("-fx-padding: 50; "
                + "-fx-background-color: rgba(243, 237, 226, 0.85); "
                + "-fx-border-color: #BDC9A9; "
                + "-fx-border-width: 3px; "
                + "-fx-border-radius: 15; "
                + "-fx-background-radius: 15;");

        StackPane root = new StackPane(bgImageView, content);
        Scene splashScene = new Scene(root, 1300, 780);

        primaryStage.setScene(splashScene);
        primaryStage.setTitle("TagGo - Welcome");
        primaryStage.show();

        // Typewriter Animation
        Timeline typewriter = new Timeline(new KeyFrame(Duration.millis(120), e -> {
            if (charIndex < WELCOME_TEXT.length()) {
                typewriterText.setText(typewriterText.getText() + WELCOME_TEXT.charAt(charIndex));
                charIndex++;
            }
        }));
        typewriter.setCycleCount(WELCOME_TEXT.length());
        typewriter.play();

        // Delay then move to Login
        PauseTransition pause = new PauseTransition(Duration.seconds(3.2));
        pause.setOnFinished(e -> {
            if (SceneController.getLoginScene() != null) {
                SceneController.changeScene(SceneController.getLoginScene());
            } else {
                SceneController.changeScene(new LoginView().getScene());
            }
        });
        pause.play();

        // Allow clicking anywhere to skip
        root.setOnMouseClicked(e -> {
            pause.stop();
            if (SceneController.getLoginScene() != null) {
                SceneController.changeScene(SceneController.getLoginScene());
            } else {
                SceneController.changeScene(new LoginView().getScene());
            }
        });
    }
}
