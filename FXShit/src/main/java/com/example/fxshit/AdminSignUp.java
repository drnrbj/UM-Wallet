package com.example.fxshit;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import org.mindrot.jbcrypt.BCrypt;

import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.mindrot.jbcrypt.BCrypt;

    public class AdminSignUp {

        @FXML
        private ImageView backBtn1;
        @FXML
        private TextField adminNameField;
        @FXML
        private TextField adminIdField;
        @FXML
        private TextField adminEmailField;
        @FXML
        private TextField adminMobileNumberField;
        @FXML
        private PasswordField adminPasswordField;
        @FXML
        private PasswordField adminConfirmPasswordField;

        private Stage stage;
        private Scene scene;

        @FXML
        void handleAdminSignUp(ActionEvent event) throws IOException {
            String adminName = adminNameField.getText();
            int adminId = Integer.parseInt(adminIdField.getText());
            String adminEmail = adminEmailField.getText();
            String adminContact = adminMobileNumberField.getText();
            String adminPassword = adminPasswordField.getText();

            Admin admin = new Admin(adminName, adminId, adminEmail, adminContact, adminPassword);
            boolean success = DatabaseUtil.insertAdmin(admin);
            if (success) {
                showAlert(Alert.AlertType.INFORMATION, "Admin Created", "Admin created successfully!");

                FXMLLoader fxmlLoader = new FXMLLoader(LoginApp.class.getResource("Login.fxml"));
                stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                scene = new Scene(fxmlLoader.load());
                stage.setScene(scene);
                stage.centerOnScreen();
                stage.show();
            } else {
                showAlert(AlertType.ERROR, "Sign-Up Failed", "Failed to create account. Try again later.");
            }
        }

        private void showAlert(AlertType type, String title, String message) {
            Alert alert = new Alert(type);
            alert.setTitle(title);
            alert.setHeaderText(null);
            alert.setContentText(message);
            alert.showAndWait();
        }

        // Helper method for email validation
        private boolean isValidAdminEmail(String email) {
            String emailRegex = "^[a-zA-Z]{1}\\.[a-zA-Z]+\\.[0-6]+@umindanao\\.edu\\.ph$";
            return email.matches(emailRegex);
        }

        @FXML
        void handleBackToLogIn(MouseEvent event) throws IOException {
            FXMLLoader fxmlLoader = new FXMLLoader(LoginApp.class.getResource("Login.fxml"));
            stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            scene = new Scene(fxmlLoader.load());
            stage.setScene(scene);
            stage.show();
        }

    }



