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
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class MainScreen {

    private Stage primaryStage;


    private Label timeLabel;
    private Label totalLabel;
    private TextField cashField;
    private Label changeLabel;
    private TextArea receiptArea;


    private double totalAmount = 0.0;


    private final double BURGER_PRICE = 18.00;
    private final double PIZZA_PRICE = 12.00;
    private final double PASTA_PRICE = 10.00;
    private final double CAKE_PRICE = 5.00;
    private final double ICE_CREAM_PRICE = 32.00;
    private final double SODA_PRICE = 23.00;
    private final double JUICE_PRICE = 17.00;
    private final double COFFEE_PRICE = 13.50;

    public MainScreen(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public void show() {

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #f4f4f4;");

        HBox topBar = createHeader();
        root.setTop(topBar);


        VBox centerContent = new VBox(20);
        centerContent.setPadding(new Insets(20));


        HBox welcomeBox = new HBox(10);
        welcomeBox.setAlignment(Pos.CENTER_LEFT);


        ImageView welcomeIcon = createImageView("welcome-icon.png", 40, 40);
        if (welcomeIcon == null) {
            Label welcomeEmoji = new Label("👋");
            welcomeEmoji.setFont(Font.font(30));
            welcomeBox.getChildren().add(welcomeEmoji);
        } else {
            welcomeBox.getChildren().add(welcomeIcon);
        }

        Label welcomeLabel = new Label("Welcome to Lebajoa's Food Paradise!");
        welcomeLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        welcomeLabel.setTextFill(Color.web("#2C3E50"));
        welcomeBox.getChildren().add(welcomeLabel);


        GridPane menuGrid = new GridPane();
        menuGrid.setHgap(20);
        menuGrid.setVgap(20);
        menuGrid.setAlignment(Pos.CENTER);


        VBox dinnerSection = createDinnerSection();
        VBox dessertSection = createDessertSection();
        VBox drinksSection = createDrinksSection();


        menuGrid.add(dinnerSection, 0, 0);
        menuGrid.add(dessertSection, 1, 0);
        menuGrid.add(drinksSection, 2, 0);

        centerContent.getChildren().addAll(welcomeBox, menuGrid);
        root.setCenter(centerContent);

        // Order Summary & Payment
        VBox rightPanel = createPaymentPanel();
        root.setRight(rightPanel);


        HBox bottomBar = createBottomButtons();
        root.setBottom(bottomBar);

        Scene scene = new Scene(root, 1300, 750);
        primaryStage.setTitle("Lebajoa's Food Paradise - POS System");
        primaryStage.setScene(scene);
        primaryStage.show();


        updateTime();
    }

    private HBox createHeader() {
        HBox header = new HBox(20);
        header.setPadding(new Insets(15));
        header.setAlignment(Pos.CENTER_LEFT);
        header.setStyle("-fx-background-color: #2C3E50;");


        HBox logoBox = new HBox(10);
        logoBox.setAlignment(Pos.CENTER);


        ImageView logoIcon = createImageView("logo-real.png", 50, 50);
        if (logoIcon != null) {
            logoBox.getChildren().add(logoIcon);
        } else {

            Label logoEmoji = new Label("🍔");
            logoEmoji.setFont(Font.font("Arial", FontWeight.BOLD, 40));
            logoEmoji.setTextFill(Color.web("#F39C12"));
            logoBox.getChildren().add(logoEmoji);
        }

        Label logoText = new Label("LEBAJOA'S");
        logoText.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        logoText.setTextFill(Color.WHITE);

        Label logoText2 = new Label("FOOD PARADISE");
        logoText2.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        logoText2.setTextFill(Color.web("#F39C12"));

        VBox logoTextGroup = new VBox(-5);
        logoTextGroup.getChildren().addAll(logoText, logoText2);

        logoBox.getChildren().add(logoTextGroup);


        timeLabel = new Label();
        timeLabel.setFont(Font.font("Arial", 16));
        timeLabel.setTextFill(Color.WHITE);


        ImageView clockIcon = createImageView("clock-icon.png", 20, 20);
        HBox timeBox = new HBox(5);
        timeBox.setAlignment(Pos.CENTER_RIGHT);

        if (clockIcon != null) {
            timeBox.getChildren().add(clockIcon);
        } else {
            Label clockEmoji = new Label("⏰");
            clockEmoji.setFont(Font.font(16));
            clockEmoji.setTextFill(Color.WHITE);
            timeBox.getChildren().add(clockEmoji);
        }
        timeBox.getChildren().add(timeLabel);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        header.getChildren().addAll(logoBox, spacer, timeBox);
        return header;
    }

    private VBox createDinnerSection() {
        VBox section = new VBox(15);
        section.setPadding(new Insets(15));
        section.setPrefWidth(250);
        section.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-border-color: #ddd; -fx-border-radius: 15;");


        HBox titleBox = new HBox(10);
        titleBox.setAlignment(Pos.CENTER_LEFT);

        ImageView titleIcon = createImageView("dinner-icon.png", 30, 30);
        if (titleIcon != null) {
            titleBox.getChildren().add(titleIcon);
        } else {
            Label titleEmoji = new Label("🍽️");
            titleEmoji.setFont(Font.font(20));
            titleBox.getChildren().add(titleEmoji);
        }

        Label title = new Label("DINNER");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        title.setTextFill(Color.web("#E74C3C"));
        titleBox.getChildren().add(title);


        VBox itemsBox = new VBox(10);


        HBox burgerBox = createMenuItemWithImage("burger-real.png", "Burger", BURGER_PRICE);
        CheckBox burgerCheck = new CheckBox();
        burgerCheck.setOnAction(e -> updateTotal(burgerCheck.isSelected() ? BURGER_PRICE : -BURGER_PRICE));
        HBox burgerItem = new HBox(10);
        burgerItem.setAlignment(Pos.CENTER_LEFT);
        burgerItem.getChildren().addAll(burgerCheck, burgerBox);


        HBox pizzaBox = createMenuItemWithImage("pizza-real.png", "Pizza", PIZZA_PRICE);
        CheckBox pizzaCheck = new CheckBox();
        pizzaCheck.setOnAction(e -> updateTotal(pizzaCheck.isSelected() ? PIZZA_PRICE : -PIZZA_PRICE));
        HBox pizzaItem = new HBox(10);
        pizzaItem.setAlignment(Pos.CENTER_LEFT);
        pizzaItem.getChildren().addAll(pizzaCheck, pizzaBox);


        HBox pastaBox = createMenuItemWithImage("pasta-real.png", "Pasta", PASTA_PRICE);
        CheckBox pastaCheck = new CheckBox();
        pastaCheck.setOnAction(e -> updateTotal(pastaCheck.isSelected() ? PASTA_PRICE : -PASTA_PRICE));
        HBox pastaItem = new HBox(10);
        pastaItem.setAlignment(Pos.CENTER_LEFT);
        pastaItem.getChildren().addAll(pastaCheck, pastaBox);

        itemsBox.getChildren().addAll(burgerItem, pizzaItem, pastaItem);

        section.getChildren().addAll(titleBox, itemsBox);
        return section;
    }

    private VBox createDessertSection() {
        VBox section = new VBox(15);
        section.setPadding(new Insets(15));
        section.setPrefWidth(250);
        section.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-border-color: #ddd; -fx-border-radius: 15;");

        HBox titleBox = new HBox(10);
        titleBox.setAlignment(Pos.CENTER_LEFT);

        ImageView titleIcon = createImageView("dessert-icon.png", 30, 30);
        if (titleIcon != null) {
            titleBox.getChildren().add(titleIcon);
        } else {
            Label titleEmoji = new Label("🍰");
            titleEmoji.setFont(Font.font(20));
            titleBox.getChildren().add(titleEmoji);
        }

        Label title = new Label("DESSERT");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        title.setTextFill(Color.web("#9B59B6"));
        titleBox.getChildren().add(title);

        ToggleGroup dessertGroup = new ToggleGroup();


        HBox cakeBox = createMenuItemWithImage("cake-real.png", "Cake", CAKE_PRICE);
        RadioButton cakeBtn = new RadioButton();
        cakeBtn.setToggleGroup(dessertGroup);
        cakeBtn.setOnAction(e -> {
            if (cakeBtn.isSelected()) updateTotal(CAKE_PRICE);
        });
        HBox cakeItem = new HBox(10);
        cakeItem.setAlignment(Pos.CENTER_LEFT);
        cakeItem.getChildren().addAll(cakeBtn, cakeBox);


        HBox iceCreamBox = createMenuItemWithImage("icecream-real.png", "Ice Cream", ICE_CREAM_PRICE);
        RadioButton iceCreamBtn = new RadioButton();
        iceCreamBtn.setToggleGroup(dessertGroup);
        iceCreamBtn.setOnAction(e -> {
            if (iceCreamBtn.isSelected()) updateTotal(ICE_CREAM_PRICE);
        });
        HBox iceCreamItem = new HBox(10);
        iceCreamItem.setAlignment(Pos.CENTER_LEFT);
        iceCreamItem.getChildren().addAll(iceCreamBtn, iceCreamBox);

        VBox itemsBox = new VBox(10);
        itemsBox.getChildren().addAll(cakeItem, iceCreamItem);

        section.getChildren().addAll(titleBox, itemsBox);
        return section;
    }

    private VBox createDrinksSection() {
        VBox section = new VBox(15);
        section.setPadding(new Insets(15));
        section.setPrefWidth(250);
        section.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-border-color: #ddd; -fx-border-radius: 15;");


        HBox titleBox = new HBox(10);
        titleBox.setAlignment(Pos.CENTER_LEFT);

        ImageView titleIcon = createImageView("drinks-icon.png", 30, 30);
        if (titleIcon != null) {
            titleBox.getChildren().add(titleIcon);
        } else {
            Label titleEmoji = new Label("🥤");
            titleEmoji.setFont(Font.font(20));
            titleBox.getChildren().add(titleEmoji);
        }

        Label title = new Label("DRINKS");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        title.setTextFill(Color.web("#3498DB"));
        titleBox.getChildren().add(title);


        MenuButton drinksMenu = new MenuButton("Select Drink");
        drinksMenu.setStyle("-fx-background-color: #3498DB; -fx-text-fill: white; -fx-font-weight: bold;");
        drinksMenu.setPrefWidth(200);


        MenuItem sodaItem = new MenuItem("Soda - M" + SODA_PRICE);
        MenuItem juiceItem = new MenuItem("Juice - M" + JUICE_PRICE);
        MenuItem coffeeItem = new MenuItem("Coffee - M" + COFFEE_PRICE);

        ImageView sodaIcon = createImageView("soda-real.png", 20, 20);
        if (sodaIcon != null) {
            sodaItem.setGraphic(sodaIcon);
        }

        ImageView juiceIcon = createImageView("juice-real.png", 20, 20);
        if (juiceIcon != null) {
            juiceItem.setGraphic(juiceIcon);
        }

        ImageView coffeeIcon = createImageView("coffee-real.png", 20, 20);
        if (coffeeIcon != null) {
            coffeeItem.setGraphic(coffeeIcon);
        }

        sodaItem.setOnAction(e -> {
            drinksMenu.setText("Soda");
            updateTotal(SODA_PRICE);
        });

        juiceItem.setOnAction(e -> {
            drinksMenu.setText("Juice");
            updateTotal(JUICE_PRICE);
        });

        coffeeItem.setOnAction(e -> {
            drinksMenu.setText("Coffee");
            updateTotal(COFFEE_PRICE);
        });

        drinksMenu.getItems().addAll(sodaItem, juiceItem, coffeeItem);

        section.getChildren().addAll(titleBox, drinksMenu);
        return section;
    }

    private HBox createMenuItemWithImage(String imageName, String itemName, double price) {
        HBox box = new HBox(10);
        box.setAlignment(Pos.CENTER_LEFT);

        ImageView foodImage = createImageView(imageName, 50, 50);
        if (foodImage != null) {

            DropShadow shadow = new DropShadow();
            shadow.setRadius(5);
            foodImage.setEffect(shadow);
            box.getChildren().add(foodImage);
        }

        Label nameLabel = new Label(itemName);
        nameLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 14));

        Label priceLabel = new Label("M" + String.format("%.2f", price));
        priceLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        priceLabel.setTextFill(Color.web("#27AE60"));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        box.getChildren().addAll(nameLabel, spacer, priceLabel);
        return box;
    }

    private ImageView createImageView(String filename, int width, int height) {
        try {
            String imagePath = "/com/example/foodrestaurantsystem/images/" + filename;
            Image image = new Image(getClass().getResourceAsStream(imagePath));
            if (image == null || image.isError()) {
                return null;
            }
            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(width);
            imageView.setFitHeight(height);
            imageView.setPreserveRatio(true);
            return imageView;
        } catch (Exception e) {
            return null;
        }
    }

    private VBox createPaymentPanel() {
        VBox panel = new VBox(20);
        panel.setPadding(new Insets(20));
        panel.setPrefWidth(350);
        panel.setStyle("-fx-background-color: white; -fx-border-color: #ddd;");


        HBox summaryBox = new HBox(10);
        summaryBox.setAlignment(Pos.CENTER_LEFT);

        ImageView summaryIcon = createImageView("receipt-icon.png", 25, 25);
        if (summaryIcon != null) {
            summaryBox.getChildren().add(summaryIcon);
        } else {
            Label summaryEmoji = new Label("🧾");
            summaryEmoji.setFont(Font.font(20));
            summaryBox.getChildren().add(summaryEmoji);
        }

        Label summaryTitle = new Label("ORDER SUMMARY");
        summaryTitle.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        summaryBox.getChildren().add(summaryTitle);


        receiptArea = new TextArea();
        receiptArea.setEditable(false);
        receiptArea.setPrefHeight(150);
        receiptArea.setStyle("-fx-control-inner-background: #f9f9f9; -fx-font-family: 'Courier New';");


        HBox totalRow = new HBox(10);
        totalRow.setAlignment(Pos.CENTER_RIGHT);
        Label totalText = new Label("TOTAL:");
        totalText.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        totalLabel = new Label("M0.00");
        totalLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        totalLabel.setTextFill(Color.web("#27AE60"));
        totalRow.getChildren().addAll(totalText, totalLabel);


        HBox paymentBox = new HBox(10);
        paymentBox.setAlignment(Pos.CENTER_LEFT);

        ImageView paymentIcon = createImageView("payment-icon.png", 25, 25);
        if (paymentIcon != null) {
            paymentBox.getChildren().add(paymentIcon);
        } else {
            Label paymentEmoji = new Label("💳");
            paymentEmoji.setFont(Font.font(20));
            paymentBox.getChildren().add(paymentEmoji);
        }

        Label paymentTitle = new Label("PAYMENT");
        paymentTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        paymentBox.getChildren().add(paymentTitle);

        HBox cashRow = new HBox(10);
        cashRow.setAlignment(Pos.CENTER_LEFT);
        Label cashLabel = new Label("Cash Paid (M):");
        cashLabel.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        cashField = new TextField();
        cashField.setPromptText("Enter amount in Maloti");
        cashField.setPrefWidth(150);
        cashField.setStyle("-fx-padding: 8; -fx-background-radius: 5;");
        cashRow.getChildren().addAll(cashLabel, cashField);


        HBox changeRow = new HBox(10);
        changeRow.setAlignment(Pos.CENTER_LEFT);
        Label changeText = new Label("Change:");
        changeText.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        changeLabel = new Label("M0.00");
        changeLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        changeLabel.setTextFill(Color.web("#E74C3C"));
        changeRow.getChildren().addAll(changeText, changeLabel);


        Button calcChangeBtn = new Button("CALCULATE CHANGE");
        calcChangeBtn.setPrefWidth(300);
        calcChangeBtn.setPrefHeight(40);

        ImageView calcIcon = createImageView("calculate-icon.png", 20, 20);
        if (calcIcon != null) {
            calcChangeBtn.setGraphic(calcIcon);
        } else {
            Label calcEmoji = new Label("💰");
            calcEmoji.setFont(Font.font(16));
            calcChangeBtn.setGraphic(calcEmoji);
        }
        calcChangeBtn.setContentDisplay(ContentDisplay.LEFT);
        calcChangeBtn.setStyle("-fx-background-color: #3498DB; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-padding: 10; -fx-background-radius: 5;");
        calcChangeBtn.setOnAction(e -> calculateChange());


        Button saveBtn = new Button("SAVE TO NOTEPAD");
        saveBtn.setPrefWidth(300);
        saveBtn.setPrefHeight(40);

        ImageView saveIcon = createImageView("save-icon.png", 20, 20);
        if (saveIcon != null) {
            saveBtn.setGraphic(saveIcon);
        } else {
            Label saveEmoji = new Label("💾");
            saveEmoji.setFont(Font.font(16));
            saveBtn.setGraphic(saveEmoji);
        }
        saveBtn.setContentDisplay(ContentDisplay.LEFT);
        saveBtn.setStyle("-fx-background-color: #27AE60; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-padding: 10; -fx-background-radius: 5;");
        saveBtn.setOnAction(e -> saveToFile());

        panel.getChildren().addAll(
                summaryBox, receiptArea, totalRow,
                new Separator(),
                paymentBox, cashRow, changeRow, calcChangeBtn, saveBtn
        );

        return panel;
    }

    private HBox createBottomButtons() {
        HBox bottomBar = new HBox(20);
        bottomBar.setPadding(new Insets(15));
        bottomBar.setAlignment(Pos.CENTER);
        bottomBar.setStyle("-fx-background-color: #2C3E50;");


        Button resetBtn = new Button("RESET ORDER");
        resetBtn.setPrefHeight(40);

        ImageView resetIcon = createImageView("reset-icon.png", 20, 20);
        if (resetIcon != null) {
            resetBtn.setGraphic(resetIcon);
        } else {
            Label resetEmoji = new Label("🔄");
            resetEmoji.setFont(Font.font(16));
            resetBtn.setGraphic(resetEmoji);
        }
        resetBtn.setContentDisplay(ContentDisplay.LEFT);
        resetBtn.setStyle("-fx-background-color: #F39C12; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-padding: 10 20; -fx-background-radius: 5;");
        resetBtn.setOnAction(e -> resetOrder());


        Button exitBtn = new Button("EXIT");
        exitBtn.setPrefHeight(40);

        ImageView exitIcon = createImageView("exit-icon.png", 20, 20);
        if (exitIcon != null) {
            exitBtn.setGraphic(exitIcon);
        } else {
            Label exitEmoji = new Label("🚪");
            exitEmoji.setFont(Font.font(16));
            exitBtn.setGraphic(exitEmoji);
        }
        exitBtn.setContentDisplay(ContentDisplay.LEFT);
        exitBtn.setStyle("-fx-background-color: #E74C3C; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-padding: 10 20; -fx-background-radius: 5;");
        exitBtn.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Exit");
            alert.setHeaderText("Are you sure you want to exit?");
            alert.showAndWait().ifPresent(response -> {
                if (response == ButtonType.OK) {
                    primaryStage.close();
                }
            });
        });


        Glow glow = new Glow();
        resetBtn.setOnMouseEntered(e -> resetBtn.setEffect(glow));
        resetBtn.setOnMouseExited(e -> resetBtn.setEffect(null));
        exitBtn.setOnMouseEntered(e -> exitBtn.setEffect(glow));
        exitBtn.setOnMouseExited(e -> exitBtn.setEffect(null));

        bottomBar.getChildren().addAll(resetBtn, exitBtn);
        return bottomBar;
    }

    private void updateTotal(double amount) {
        totalAmount += amount;
        totalLabel.setText(String.format("M%.2f", totalAmount));
        updateReceipt();
    }

    private void updateReceipt() {
        receiptArea.setText("=================================\n" +
                "    LEBAJOA'S FOOD PARADISE\n" +
                "=================================\n" +
                "Current Order:\n" +
                "Total: M" + String.format("%.2f", totalAmount) + "\n" +
                "Time: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) + "\n" +
                "=================================");
    }

    private void calculateChange() {
        try {
            double cashPaid = Double.parseDouble(cashField.getText());
            double change = cashPaid - totalAmount;

            if (change >= 0) {
                changeLabel.setText(String.format("M%.2f", change));
                changeLabel.setTextFill(Color.GREEN);


                receiptArea.appendText("\nCash Paid: M" + String.format("%.2f", cashPaid) +
                        "\nChange: M" + String.format("%.2f", change));
            } else {
                changeLabel.setText("Insufficient payment!");
                changeLabel.setTextFill(Color.RED);
            }
        } catch (NumberFormatException e) {
            changeLabel.setText("Invalid amount!");
            changeLabel.setTextFill(Color.RED);
        }
    }

    private void resetOrder() {
        totalAmount = 0.0;
        totalLabel.setText("M0.00");
        cashField.clear();
        changeLabel.setText("M0.00");
        updateReceipt();
    }

    private void updateTime() {
        Thread timeThread = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(1000);
                    javafx.application.Platform.runLater(() -> {
                        LocalDateTime now = LocalDateTime.now();
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                        timeLabel.setText(now.format(formatter));
                    });
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        timeThread.setDaemon(true);
        timeThread.start();
    }

    private void saveToFile() {
        StringBuilder transaction = new StringBuilder();
        transaction.append("Order Total: M").append(String.format("%.2f", totalAmount)).append("\n");

        if (!cashField.getText().isEmpty()) {
            try {
                double cash = Double.parseDouble(cashField.getText());
                transaction.append("Cash Paid: M").append(String.format("%.2f", cash)).append("\n");
                transaction.append("Change: M").append(changeLabel.getText().replace("M", "")).append("\n");
            } catch (NumberFormatException e) {

            }
        }

        transaction.append("Time: ").append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

        FileHandler.saveTransaction(transaction.toString());

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Saved");
        alert.setHeaderText("Transaction Saved");
        alert.setContentText("Transaction has been saved to transactions.txt");
        alert.showAndWait();
    }
}