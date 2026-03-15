package com.example.foodrestaurantsystem;

import javafx.application.Application;
import javafx.stage.Stage;

public class RestaurantApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        // show the login screen
        LoginScreen loginScreen = new LoginScreen(primaryStage);
        loginScreen.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}