package com.example.fxshit;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Dashboard extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(LoginApp.class.getResource("Dashboard.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        String css = getClass().getResource("Dashboard.css").toExternalForm();
        scene.getStylesheets().add(css);
        stage.setTitle("UM WALLET");
        stage.setScene(scene);
        stage.show();
    }
}
