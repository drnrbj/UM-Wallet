package com.example.fxshit;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Pagination;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(LoginApp.class.getResource("Login.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        String loginCss = getClass().getResource("Login.css").toExternalForm();
        scene.getStylesheets().add(loginCss);
        stage.setTitle("UM WALLET");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();


    }


    public static void main(String[] args) {
        launch();
    }
}