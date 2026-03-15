package com.example.foodrestaurantsystem;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.Glow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.animation.PauseTransition;
import javafx.util.Duration;

public class LoginScreen {

    private Stage primaryStage;

    public LoginScreen(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public void show() {
        // Main container
        BorderPane root = new BorderPane();


        root.setStyle("-fx-background-color: linear-gradient(to bottom, #2C3E50, #4CA1AF);");

        // login page
        VBox loginBox = new VBox(20);
        loginBox.setAlignment(Pos.CENTER);
        loginBox.setPadding(new Insets(40));
        loginBox.setMaxWidth(400);
        loginBox.setMaxHeight(600);


        DropShadow dropShadow = new DropShadow();
        dropShadow.setRadius(20);
        dropShadow.setOffsetX(5);
        dropShadow.setOffsetY(5);
        dropShadow.setColor(Color.color(0, 0, 0, 0.3));
        loginBox.setEffect(dropShadow);

        loginBox.setStyle("-fx-background-color: white; " +
                "-fx-background-radius: 15; " +
                "-fx-border-radius: 15;");


        HBox logoBox = new HBox(10);
        logoBox.setAlignment(Pos.CENTER);


        Label logoIcon = new Label("🍔");
        logoIcon.setFont(Font.font("Arial", FontWeight.BOLD, 60));
        logoIcon.setTextFill(Color.web("#E74C3C"));

        Label logoText = new Label(" LEBAJOA'S FOOD\nPARADISE");
        logoText.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        logoText.setTextFill(Color.web("#2C3E50"));
        logoText.setAlignment(Pos.CENTER_LEFT);

        logoBox.getChildren().addAll(logoIcon, logoText);

        Glow logoGlow = new Glow(0.5);
        logoBox.setEffect(logoGlow);

        Label titleLabel = new Label("Restaurant Login");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        titleLabel.setTextFill(Color.web("#2C3E50"));


        HBox userBox = new HBox(10);
        userBox.setAlignment(Pos.CENTER_LEFT);
        Label userIcon = new Label("👤");
        userIcon.setFont(Font.font(20));
        userBox.getChildren().add(userIcon);

        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter username");
        usernameField.setPrefWidth(250);
        usernameField.setStyle("-fx-padding: 10; -fx-background-radius: 5;");
        userBox.getChildren().add(usernameField);

        HBox passBox = new HBox(10);
        passBox.setAlignment(Pos.CENTER_LEFT);
        Label passIcon = new Label("🔑");
        passIcon.setFont(Font.font(20));
        passBox.getChildren().add(passIcon);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter password");
        passwordField.setPrefWidth(250);
        passwordField.setStyle("-fx-padding: 10; -fx-background-radius: 5;");
        passBox.getChildren().add(passwordField);


        Button loginButton = new Button("LOGIN");
        loginButton.setPrefWidth(250);
        loginButton.setPrefHeight(40);


        Label loginIcon = new Label("🔐");
        loginIcon.setFont(Font.font(16));
        loginIcon.setTextFill(Color.WHITE);
        loginButton.setGraphic(loginIcon);
        loginButton.setContentDisplay(ContentDisplay.LEFT);

        loginButton.setStyle("-fx-background-color: #4CA1AF; " +
                "-fx-text-fill: white; " +
                "-fx-font-size: 16px; " +
                "-fx-font-weight: bold; " +
                "-fx-background-radius: 5;");


        Glow glow = new Glow();
        loginButton.setOnMouseEntered(e -> loginButton.setEffect(glow));
        loginButton.setOnMouseExited(e -> loginButton.setEffect(null));


        Label statusLabel = new Label();
        statusLabel.setTextFill(Color.RED);


        loginBox.getChildren().addAll(
                logoBox,
                titleLabel,
                new Separator(),
                userBox,
                passBox,
                loginButton,
                statusLabel
        );


        root.setCenter(loginBox);


        Scene scene = new Scene(root, 800, 600);


        primaryStage.setTitle("Food Restaurant System - Login");
        primaryStage.setScene(scene);
        primaryStage.show();


        loginButton.setOnAction(e -> {
            String username = usernameField.getText();
            String password = passwordField.getText();


            if (username.equals("Lebajoa") && password.equals("1234")) {
                statusLabel.setTextFill(Color.GREEN);
                statusLabel.setText("Login successful! Loading...");


                PauseTransition pause = new PauseTransition(Duration.seconds(1));
                pause.setOnFinished(event -> {
                    MainScreen mainScreen = new MainScreen(primaryStage);
                    mainScreen.show();
                });
                pause.play();

            } else {
                statusLabel.setText("Invalid username or password!");
                statusLabel.setTextFill(Color.RED);
            }
        });
    }
}