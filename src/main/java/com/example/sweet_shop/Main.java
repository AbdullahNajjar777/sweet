package com.example.sweet_shop;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {
    private static Stage stg;

    @Override
    public void start(Stage primaryStage) throws IOException {
        stg = primaryStage;
        primaryStage.setResizable(false);

        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        primaryStage.setTitle("Sweet Shop");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public void changeScene(String fxml,int width, int height) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource(fxml));
        Scene newScene = new Scene(root, width, height);
        stg.setScene(newScene);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
