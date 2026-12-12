package com.mycompany.javafx;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
        Label titleLabel = new Label("匯率換算");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #5d3b8c;");

        Label amountLabel = new Label("外幣金額：");
        amountLabel.setMinWidth(70);
        amountLabel.setStyle("-fx-text-fill: #4a3566; -fx-font-size: 14px;");

        TextField amountField = new TextField();
        amountField.setPromptText("輸入外幣金額");
        amountField.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #3e2b59; -fx-border-color: #cbb6eb; -fx-border-radius: 8px; -fx-background-radius: 8px;");

        Label rateLabel = new Label("匯率：");
        rateLabel.setMinWidth(70);
        rateLabel.setStyle("-fx-text-fill: #4a3566; -fx-font-size: 14px;");

        TextField rateField = new TextField();
        rateField.setPromptText("輸入匯率");
        rateField.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #3e2b59; -fx-border-color: #cbb6eb; -fx-border-radius: 8px; -fx-background-radius: 8px;");

        Button convertBtn = new Button("換算");
        convertBtn.setStyle("-fx-background-color: #9f7aea; -fx-text-fill: #ffffff; -fx-font-weight: bold; -fx-background-radius: 10px; -fx-padding: 7px 22px;");

        Label resultLabel = new Label("0.0 元");
        resultLabel.setStyle("-fx-text-fill: #4a3566; -fx-font-size: 15px; -fx-font-weight: bold;");

        HBox amountBox = new HBox(10, amountLabel, amountField);
        amountBox.setAlignment(Pos.CENTER_LEFT);

        HBox rateBox = new HBox(10, rateLabel, rateField);
        rateBox.setAlignment(Pos.CENTER_LEFT);

        VBox root = new VBox(12, titleLabel, amountBox, rateBox, convertBtn, resultLabel);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);
        // 整個底色改成淡紫色
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #faf7ff, #e6d6ff);");

        Exchange exchange = new Exchange();

        convertBtn.setOnAction(event -> {
            try {
                double amount = Double.parseDouble(amountField.getText().trim());
                double rate = Double.parseDouble(rateField.getText().trim());

                exchange.setAmount(amount);
                exchange.setRate(rate);
                double twd = exchange.toTWD();

                resultLabel.setText(twd + " 元");
            } catch (NumberFormatException e) {
                resultLabel.setText("請輸入正確數字");
            }
        });

        Scene scene = new Scene(root, 340, 250);
        primaryStage.setTitle("匯率換算");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

class Exchange {
    private double amount;
    private double rate;

    public void setAmount(double a) {
        this.amount = a;
    }

    public void setRate(double r) {
        this.rate = r;
    }

    public double toTWD() {
        return amount * rate;
    }
}