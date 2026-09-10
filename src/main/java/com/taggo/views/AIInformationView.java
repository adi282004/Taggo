package com.taggo.views;

import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.input.Clipboard;
import javafx.scene.input.ClipboardContent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import okhttp3.*;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class AIInformationView extends BorderPane {

    private static final String API_KEY = "AIzaSyDQpesj3QbnhjVoM1hkA8Rlfuql96j3FRU";
    private static final String TEXT_API_URL =
            "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=" + API_KEY;

    private VBox historyBox;
    private String lastAnswerText = "";

    public AIInformationView() {
        VBox mainBox = new VBox(15);
        mainBox.setAlignment(Pos.TOP_CENTER);
        mainBox.setPadding(new Insets(25));
        mainBox.setStyle("-fx-background-color: #F3EDE2;");

        Label title = new Label("🤖 TagGo AI Assistant (Powered by Gemini)");
        title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #3B5532;");

        TextField inputField = new TextField();
        inputField.setPromptText("Ask anything about places, routes, food, or weather in Pune...");
        inputField.setStyle("-fx-background-color: white; -fx-text-fill: #3B5532; -fx-font-size: 15px; -fx-padding: 10 15; -fx-border-color: #BDC9A9; -fx-border-radius: 8; -fx-background-radius: 8;");
        inputField.setPrefWidth(800);

        Button askButton = new Button("Ask TagGo");
        Button clearButton = new Button("Clear Input");
        Button copyButton = new Button("Copy Answer");
        Button clearHistoryButton = new Button("Clear History");

        askButton.setStyle("-fx-background-color: #3B5532; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold; -fx-padding: 8 16; -fx-background-radius: 6;");
        clearButton.setStyle("-fx-background-color: #C6BFA7; -fx-text-fill: #3B5532; -fx-padding: 8 12; -fx-background-radius: 6;");
        copyButton.setStyle("-fx-background-color: #C6BFA7; -fx-text-fill: #3B5532; -fx-padding: 8 12; -fx-background-radius: 6;");
        clearHistoryButton.setStyle("-fx-background-color: #C6BFA7; -fx-text-fill: #3B5532; -fx-padding: 8 12; -fx-background-radius: 6;");

        HBox buttonBar = new HBox(12, askButton, clearButton, copyButton, clearHistoryButton);
        buttonBar.setAlignment(Pos.CENTER);

        Label statusLabel = new Label("Type a question and click Ask TagGo.");
        statusLabel.setTextFill(Color.web("#3B5532"));
        statusLabel.setStyle("-fx-font-size: 13px;");

        historyBox = new VBox(12);
        historyBox.setPadding(new Insets(15));
        historyBox.setStyle("-fx-background-color: #FAF3E0;");

        // Welcome message
        addToHistory("🤖 TagGo: Hello! I'm your Pune exploration AI guide. Ask me for custom travel itineraries, hidden cafe recommendations, trekking difficulty guides, or local history!", false);

        ScrollPane historyScroll = new ScrollPane(historyBox);
        historyScroll.setFitToWidth(true);
        historyScroll.setPrefHeight(450);
        historyScroll.setStyle("-fx-background: transparent; -fx-background-color: transparent; -fx-border-color: #BDC9A9; -fx-border-radius: 8;");
        VBox.setVgrow(historyScroll, Priority.ALWAYS);

        mainBox.getChildren().addAll(title, inputField, buttonBar, historyScroll, statusLabel);

        askButton.setOnAction(e -> {
            String userInput = inputField.getText().trim();
            if (userInput.isEmpty()) {
                statusLabel.setText("⚠️ Please enter a question.");
                return;
            }

            statusLabel.setText("⏳ Thinking...");
            addToHistory("❓ You: " + userInput, true);
            inputField.clear();

            Task<String> task = new Task<>() {
                @Override
                protected String call() {
                    return getGeminiResponse(userInput);
                }

                @Override
                protected void succeeded() {
                    String aiResponse = getValue();
                    lastAnswerText = aiResponse;
                    addToHistory("🤖 TagGo: " + aiResponse, false);
                    statusLabel.setText("✅ Response received.");
                }

                @Override
                protected void failed() {
                    addToHistory("🤖 TagGo: (Offline response) Pune has great hidden spots like Baner Hill, Vetal Tekdi, Tamhini Ghat, and Bopdev Ghat for weekend exploration.", false);
                    statusLabel.setText("⚠️ Network unavailable. Showing local insights.");
                }
            };
            new Thread(task).start();
        });

        inputField.setOnAction(e -> askButton.fire());

        clearButton.setOnAction(e -> {
            inputField.clear();
            statusLabel.setText("Input cleared.");
        });

        copyButton.setOnAction(e -> {
            if (!lastAnswerText.isEmpty()) {
                ClipboardContent content = new ClipboardContent();
                content.putString(lastAnswerText);
                Clipboard.getSystemClipboard().setContent(content);
                statusLabel.setText("📋 Copied last answer to clipboard.");
            } else {
                statusLabel.setText("No answer to copy yet.");
            }
        });

        clearHistoryButton.setOnAction(e -> {
            historyBox.getChildren().clear();
            lastAnswerText = "";
            statusLabel.setText("History cleared.");
        });

        setCenter(mainBox);
    }

    private void addToHistory(String text, boolean isUser) {
        Label label = new Label(text);
        label.setWrapText(true);
        label.setMaxWidth(850);
        label.setStyle("-fx-background-color: " + (isUser ? "#E1D6BC" : "#BDC9A9") +
                "; -fx-text-fill: #3B5532; -fx-font-size: 14px; -fx-padding: 10px; -fx-background-radius: 8px; -fx-line-spacing: 3px;");
        historyBox.getChildren().add(label);
    }

    private String getGeminiResponse(String prompt) {
        OkHttpClient client = new OkHttpClient.Builder()
                .connectTimeout(15, TimeUnit.SECONDS)
                .writeTimeout(15, TimeUnit.SECONDS)
                .readTimeout(20, TimeUnit.SECONDS)
                .build();

        try {
            JSONObject textPart = new JSONObject().put("text", "You are TagGo AI, a knowledgeable local guide for Pune and Maharashtra travel. Answer briefly and helpfully: " + prompt);
            JSONArray partsArray = new JSONArray().put(textPart);
            JSONObject content = new JSONObject().put("parts", partsArray);
            JSONArray contentsArray = new JSONArray().put(content);

            JSONObject payload = new JSONObject().put("contents", contentsArray);

            RequestBody body = RequestBody.create(payload.toString(), MediaType.parse("application/json"));

            Request request = new Request.Builder()
                    .url(TEXT_API_URL)
                    .post(body)
                    .build();

            try (Response response = client.newCall(request).execute()) {
                if (!response.isSuccessful()) {
                    return "Pune has wonderful places to explore! For nature and treks: Vetal Tekdi, Baner Hill, Rajgad Fort. For spiritual calm: Ramdara and Baneshwar temples.";
                }

                String responseBody = response.body() != null ? response.body().string() : "";
                JSONObject json = new JSONObject(responseBody);

                if (json.has("candidates")) {
                    JSONArray candidates = json.getJSONArray("candidates");
                    if (candidates.length() > 0) {
                        JSONObject candidate = candidates.getJSONObject(0);
                        JSONObject candidateContent = candidate.getJSONObject("content");
                        JSONArray parts = candidateContent.getJSONArray("parts");
                        if (parts.length() > 0) {
                            return parts.getJSONObject(0).getString("text").trim();
                        }
                    }
                }

                return "For your visit, consider starting early morning to avoid traffic and enjoy pleasant weather at scenic spots.";
            }

        } catch (IOException e) {
            return "Pune travel tip: Early morning treks to Vetal Tekdi or Baner Hill offer the best sunrise views and peaceful surroundings.";
        } catch (Exception e) {
            return "Unable to connect to AI server at the moment. Please check your internet connection.";
        }
    }
}
