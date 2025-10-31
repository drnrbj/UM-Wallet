package com.example.fxshit;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import org.mindrot.jbcrypt.BCrypt;

import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SignUpController {

    @FXML
    private ImageView backBtn2;
    @FXML
    private TextField studentIdField;
    @FXML
    private TextField fullNameField;
    @FXML
    private TextField emailField;
    @FXML
    private TextField mobileNumberField;
    @FXML
    private TextField passwordField;
    @FXML
    private TextField confirmPasswordField;
    double balance = 0.0;

    private Stage stage;
    private Scene scene;

    @FXML
    void handleFinishSignUp(ActionEvent event) throws IOException {
        String fullName = fullNameField.getText();
        String studentIdText = studentIdField.getText(); // Capture the student ID as a string
        String email = emailField.getText();
        String mobileNumber = mobileNumberField.getText();
        String password = passwordField.getText();
        String confirmPassword = confirmPasswordField.getText();

        // Check if any required fields are empty
        if (fullName.isEmpty() || studentIdText.isEmpty() || email.isEmpty() || mobileNumber.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            showAlert(AlertType.ERROR, "Missing Fields", "Please fill in all fields.");
            return;
        }

        // Validate the student ID
        int studentId = 0;
        try {
            studentId = Integer.parseInt(studentIdText);  // Attempt to parse the student ID
        } catch (NumberFormatException e) {
            showAlert(AlertType.ERROR, "Invalid Student ID", "Student ID must be a valid number.");
            return; // Exit the method if the student ID is invalid
        }

        // Check if the passwords match
        if (!password.equals(confirmPassword)) {
            showAlert(AlertType.ERROR, "Password Mismatch", "Passwords do not match!");
            return;
        }

        // Validate email
        if (!isValidEmail(email)) {
            showAlert(AlertType.ERROR, "Invalid Email", "Please enter a valid email address!");
            return;
        }

        // Validate mobile number
        if (!isValidMobileNumber(mobileNumber)) {
            showAlert(AlertType.ERROR, "Invalid Mobile Number", "Please enter a valid mobile number!");
            return;
        }

        // Hash the password
        String passwordHash = BCrypt.hashpw(password, BCrypt.gensalt());

        // Create the user object
        User newUser = new User(fullName, studentId, email, mobileNumber, password, passwordHash, balance);

        // Attempt to insert the user into the database
        if (DatabaseUtil.insertUser(newUser)) {
            showAlert(AlertType.INFORMATION, "Sign-Up Successful", "Account created successfully!");

            // Transition to the login screen
            FXMLLoader fxmlLoader = new FXMLLoader(LoginApp.class.getResource("Login.fxml"));
            stage = (Stage) ((Node) event.getSource()).getScene().getWindow();  // Correctly cast the event source to Node
            scene = new Scene(fxmlLoader.load());
            stage.setScene(scene);
            stage.setResizable(false);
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

    @FXML
    void handleBackToLogIn1(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(LoginApp.class.getResource("Login.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }

    private boolean isValidEmail(String email) {
        String emailRegex = "^[a-zA-Z]{1}\\.[a-zA-Z]+\\.[0-6]+@umindanao\\.edu\\.ph$";
        Pattern pattern = Pattern.compile(emailRegex);
        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    private boolean isValidMobileNumber(String mobileNumber) {
        return mobileNumber.matches("\\d{11}");
    }
}

