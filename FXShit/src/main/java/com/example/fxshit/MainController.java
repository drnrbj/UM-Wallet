package com.example.fxshit;

import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.input.MouseEvent;
import org.mindrot.jbcrypt.BCrypt;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import static com.example.fxshit.DatabaseUtil.getConnection;

public class MainController {

    @FXML
    private CheckBox showPasswordCheckBox;
    @FXML
    private TextField showPassIdField;
    @FXML
    private TextArea transactionHistoryTextArea;
    @FXML
    private Pagination adPagination;
    @FXML
    private ImageView back1, back2, back3, back4, back5, back6, back7, back8, back9, back10, back11;
    @FXML
    private Pane receiptPane;
    @FXML
    private User currentUser;
    @FXML
    private Button confirmTopsUp1;
    @FXML
    private Pane topUpConfirm;
    @FXML
    private Label currentBalance;
    private String currentUserID;
    @FXML
    private Label banksName, bankReceiver1, bankReceiver2, bankReceiver3, banksAmount, banksDate;
    @FXML
    private Label currentBalance1;
    @FXML
    private VBox transactionsVBox;
    @FXML
    private Label accountsName1, contactsNo1, emailsAcc1, amountPay, recipientName2, recipientNumber2, serviceType1, referenceNo1, payDate1;
    @FXML
    private TextField topUpAmountField;
    @FXML
    private double balance = 0.0;
    @FXML
    private Button paySend;
    private String selectedBank;
    @FXML
    private Label recipientName1, recipientNumber1, payAmount1, serviceType, accsName, accsNum, accsEmail, payDate;
    @FXML
    private TextField amountField, studIdField, studentIdField, emailField, mobileNumberField;
    @FXML
    private PasswordField passIdField;
    @FXML
    private PasswordField passwordField, confirmPasswordField;
    @FXML
    private StackPane topUpStackPane, qrStackPane, inboxStackPane, sendMoneyStackPane, paymentHistoryStackPane, payStackPane, dashboardPane;
    @FXML
    private AnchorPane mainerPane;
    @FXML
    private Label studentName;
    @FXML
    private Button goCashIn;
    @FXML
    private Text confirmationText;
    @FXML
    private AnchorPane confirmationPane;
    @FXML
    private Pane send1, send2, send3, inbox1, pay1, pay2, pay3, pay4, qr1, payQR1, receiveQR1, localBanks, topUp, finishTopUp;
    @FXML
    private Button nextButton1, nextButton2, payButton;
    private String recipientNumberValue, recipientNameValue, selectedService;
    @FXML
    private VBox recentTransactionsContainer;
    @FXML
    private Label refNoRe,transDateRe, bankName,accountsName, contactsNo, emailsAcc, amountReceipt;
    @FXML
    private ComboBox<String> servicesBox;
    @FXML
    private Label services1;
    private String enteredAmount;
    @FXML
    private Label referenceNo11, toAccount, receiversName, toNumber, receiversNum, toEmail, receiversEmail, sendAmount, myAccount, accsName1, myNumber, accsNum1, myEmail, accsEmail1, payDate11, receiversAmount, payDate2;
    @FXML
    private TextField recipientNumber, recipientName;
    @FXML
    private Label recipient, recipient1, recipient2;
    @FXML
    private TextField payAmount;
    @FXML
    private Label amountPaid1, amountPaid2, amountPaid3;
    @FXML
    private TextField receiverStudentID;
    @FXML
    private TextField sendReceiverMoney;
    @FXML
    private Label errorLabel;
    @FXML
    private ImageView qrImg, inboxImg, dashboardImg,sendMoneyImg,paymentHistoryImg,payImg,checkqr11;
    @FXML
    private Button bdoBtn, bpiBtn, chinaBtn, metroBtn, unionBtn, topUpBtn;
    @FXML
    private ImageView bdo1, bpi2, china1, metro1, union1;
    @FXML
    private Label goCashIn1;
    @FXML
    private Button loginButton, switchAdmin, switchStudent;
    @FXML
    private Button signUpButton, qrSend;
    @FXML
    private StackPane adminsPane;
    @FXML
    private StackPane studentsPane;
    @FXML
    private ComboBox<String> loginType;
    @FXML
    private TextField employeeId;
    @FXML
    private PasswordField employeePass;

    private Stage stage;
    private Scene scene;

    @FXML
    public void showPasswordLogin() {
        showPassIdField.managedProperty().bind(showPasswordCheckBox.selectedProperty());
        showPassIdField.visibleProperty().bind(showPasswordCheckBox.selectedProperty());
        passIdField.managedProperty().bind(showPasswordCheckBox.selectedProperty().not());
        passIdField.visibleProperty().bind(showPasswordCheckBox.selectedProperty().not());
        showPassIdField.textProperty().bindBidirectional(passIdField.textProperty());
    }

    @FXML
    private void switchToAdmin(ActionEvent event){
        adminsPane.setVisible(true);
        studentsPane.setVisible(false);
    }

    @FXML
    private void switchToStudent(ActionEvent event){
        adminsPane.setVisible(false);
        studentsPane.setVisible(true);
    }


    private void switchScene(ActionEvent event, String fxmlFileName) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(fxmlFileName));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.setResizable(false);
        stage.centerOnScreen();
        stage.show();
    }

    @FXML
    void handleAdminLogin(ActionEvent event) throws IOException {
        String adminIdText = employeeId.getText(); // Access adminIdField
        String adminPasswordText = employeePass.getText(); // Access adminPasswordField

        if (adminIdText.isEmpty() || adminPasswordText.isEmpty()) {
            showAlert(AlertType.ERROR, "Login Failed", "Please enter both admin ID and password.");
            return;
        }

        int adminId = 0;
        try {
            adminId = Integer.parseInt(adminIdText);
        } catch (NumberFormatException e) {
            showAlert(AlertType.ERROR, "Invalid Admin ID", "Please enter a valid admin ID.");
            return;
        }

        Admin admin = DatabaseUtil.getAdminById(adminId);
        if (admin != null) {
            String storedPassword = admin.getAdminPassword();

            // Directly check if the entered password matches the stored password
            if (storedPassword != null && storedPassword.equals(adminPasswordText)) {
                showAlert(AlertType.INFORMATION, "Login Successful", "Welcome, " + admin.getAdminName() + "!");
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("AdminView.fxml"));
                stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                scene = new Scene(fxmlLoader.load());
                stage.setScene(scene);
                stage.setResizable(false);
                stage.centerOnScreen();
                stage.show();
            } else {
                showAlert(AlertType.ERROR, "Login Failed", "Invalid password.");
            }
        } else {
            showAlert(AlertType.ERROR, "Login Failed", "Admin not found.");
        }
    }

    @FXML
    void LoginBtnClicked(ActionEvent event) throws IOException {
        String studIdText = studIdField.getText();
        String passIdText = passIdField.getText();

        if (studIdText.isEmpty() || passIdText.isEmpty()) {
            showAlert(AlertType.ERROR, "Login Failed", "Please enter both student ID and password.");
            return;
        }

        int studentId = 0;
        try {
            studentId = Integer.parseInt(studIdText);
        } catch (NumberFormatException e) {
            showAlert(AlertType.ERROR, "Invalid Student ID", "Please enter a valid student ID.");
            return;
        }

        User user = DatabaseUtil.getUserByStudentId(studentId);
        if (user != null) {
            if (user.getPasswordHash() != null && BCrypt.checkpw(passIdText, user.getPasswordHash())) {
                showAlert(AlertType.INFORMATION, "Login Successful", "Welcome, " + user.getFullName() + "!");

                UserSession.setCurrentUser (user);

                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Dashboard.fxml"));
                Parent root = fxmlLoader.load();
                Scene dashboardScene = new Scene(root);
                String dashboardCss = getClass().getResource("Dashboard.css").toExternalForm();
                dashboardScene.getStylesheets().add(dashboardCss);

                MainController dashboardController = fxmlLoader.getController();
                dashboardController.setStudentName(user.getFullName());
                dashboardController.setCurrentBalance(user.getBalance());
                dashboardController.loginUser(user.getStudentId());
                dashboardController.startDashboard(null, null);

// Set the event handlers after the scene is initialized
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.setScene(dashboardScene);
                stage.setResizable(false);
                stage.show();

// Now add the swipe gestures
                dashboardScene.setOnSwipeLeft(e -> {
                    Pagination adPagination = (Pagination) dashboardScene.lookup("#adPagination");
                    if (adPagination != null) {
                        adPagination.setCurrentPageIndex((adPagination.getCurrentPageIndex() + 1) % adPagination.getPageCount());
                    }
                });
                dashboardScene.setOnSwipeRight(e -> {
                    Pagination adPagination = (Pagination) dashboardScene.lookup("#adPagination");
                    if (adPagination != null) {
                        int newIndex = adPagination.getCurrentPageIndex() - 1;
                        if (newIndex < 0) {
                            newIndex = adPagination.getPageCount() - 1;
                        }
                        adPagination.setCurrentPageIndex(newIndex);
                    }
                });

            } else {
                showAlert(AlertType.ERROR, "Login Failed", "Invalid password.");
            }
        } else {
            showAlert(AlertType.ERROR, "Login Failed", "User  not found.");
        }
    }

    public void setupListeners() {
        payAmount.textProperty().addListener((observable, oldValue, newValue) -> {
            enteredAmount = newValue;
        });

        servicesBox.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            selectedService = newValue;
        });
    }

    public void setStudentName(String fullName) {
        if (fullName != null) {
            studentName.setText(fullName);
        } else {
            studentName.setText("Unknown User");
        }
    }

    public void setCurrentBalance(Double balance) {
        if (balance != null) {
            currentBalance.setText(String.format("PHP %.2f", balance));
        } else {
            currentBalance.setText("0.00");
        }
    }
    public void loginUser (int studentId) {
        User user = DatabaseUtil.getUserByStudentId(studentId);
        if (user != null) {
            UserSession.setCurrentUser (user);
            currentUserID = String.valueOf(user.getStudentId());
            System.out.println("Logged in user: " + currentUserID);


            List<TransactionReceipt> transactions = DatabaseUtil.getTransactionsByStudentId(studentId);
            displayTransactions(transactions);
        } else {
            System.err.println("User  not found with ID: " + studentId);
        }
    }

    @FXML
    private void initializeDashboard() {
        try {
            User currentUser  = UserSession.getCurrentUser ();
            if (currentUser  == null) {
                showAlert("Error", "User  is not logged in.");
                return;
            }

            double balance = DatabaseUtil.getBalance(currentUser .getStudentId());
            currentBalance.setText(String.format("PHP %.2f", balance));

            // Fetch and display transactions for the logged-in user
            List<TransactionReceipt> transactions = DatabaseUtil.getTransactionsByStudentId(currentUser .getStudentId());
            displayTransactions(transactions); // Call the method to display transactions

        } catch (Exception e) {
            showAlert("Error", "Failed to load balance: " + e.getMessage());
        }
    }

    public void startDashboard(URL url, ResourceBundle rb) {
        adPagination.setPageCount(3);
        adPagination.setPageFactory(pageIndex -> {
            Pane adPane = new Pane();
            ImageView adImage = new ImageView();
            switch (pageIndex) {
                case 0:
                    adImage.setImage(new Image(getClass().getResourceAsStream("image/ads1.jpg")));
                    break;
                case 1:
                    adImage.setImage(new Image(getClass().getResourceAsStream("image/ads3.jpg")));
                    break;
                case 2:
                    adImage.setImage(new Image(getClass().getResourceAsStream("image/ads4.jpg")));
                    break;
            }
            adImage.setFitWidth(500);
            adImage.setFitHeight(300);
            adImage.setPreserveRatio(true);

            adPane.getChildren().add(adImage);
            return adPane;
        });

        adPagination.getStyleClass().add("custom-pagination");
    }

    private void showAlert(AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    void handleTopUp(ActionEvent event) {
        toggleVisibility(topUpStackPane);
        localBanks.setVisible(true);
        topUp.setVisible(false);
        finishTopUp.setVisible(false);
        topUpConfirm.setVisible(false);
    }

    @FXML
    void handleTopUp1(MouseEvent event) {
        toggleVisibility(topUpStackPane);
        localBanks.setVisible(true);
        topUp.setVisible(false);
        finishTopUp.setVisible(false);
        topUpConfirm.setVisible(false);
    }

    @FXML
    void handleBankSelection(ActionEvent event) {
        bdo1.setVisible(false);
        bpi2.setVisible(false);
        china1.setVisible(false);
        metro1.setVisible(false);
        union1.setVisible(false);

        localBanks.setVisible(false);
        topUp.setVisible(true);
        topUpConfirm.setVisible(false);
        finishTopUp.setVisible(false);

        Button clickedButton = (Button) event.getSource();

        switch (clickedButton.getId()) {
            case "bdoBtn":
                selectedBank = "BDO";
                bdo1.setVisible(true);
                break;
            case "bpiBtn":
                selectedBank = "BPI";
                bpi2.setVisible(true);
                break;
            case "chinaBtn":
                selectedBank = "China Bank";
                china1.setVisible(true);
                break;
            case "metroBtn":
                selectedBank = "Metrobank";
                metro1.setVisible(true);
                break;
            case "unionBtn":
                selectedBank = "UnionBank";
                union1.setVisible(true);
                break;
            default:
                selectedBank = null;
                break;
        }
        saveBankToDatabase(selectedBank);
    }

    private Connection databaseConnection = getConnection();

    private void saveBankToDatabase(String bankName) {
        if (bankName == null) return;

        try {
            User currentUser = UserSession.getCurrentUser();
            if (currentUser == null) {
                System.err.println("Error: User is not logged in.");
                return;
            }

            String referenceNumber = DatabaseUtil.generateReferenceNumber();

            String sql = "INSERT INTO transactions (reference_number, transaction_date, transaction_type, amount, bank_name, student_id) " +
                    "VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement pstmt = databaseConnection.prepareStatement(sql);

            pstmt.setString(1, referenceNumber); // Unique reference number
            pstmt.setTimestamp(2, java.sql.Timestamp.valueOf(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")))); // Current timestamp
            pstmt.setString(3, "Top Up"); // Fixed transaction type for this method
            pstmt.setDouble(4, Double.parseDouble(amountField.getText().trim()));
            pstmt.setString(5, bankName);
            pstmt.setInt(6, currentUser.getStudentId());

            pstmt.executeUpdate();
            System.out.println("Transaction saved to database successfully.");

        } catch (SQLException e) {
            System.err.println("Error saving transaction to database: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Error parsing amount: " + e.getMessage());
        }
    }

    @FXML
    private void handlePayment() {
        User currentUser = UserSession.getCurrentUser();
        if (currentUser == null) {
            showAlert("Error", "User is not logged in.");
            return;
        }

        double paymentAmount;
        try {
            paymentAmount = Double.parseDouble(payAmount.getText().trim());
        } catch (NumberFormatException e) {
            showAlert("Error", "Invalid payment amount.");
            return;
        }

        if (paymentAmount <= 0) {
            showAlert("Error", "Payment amount must be greater than zero.");
            return;
        }

        double currentBalanceAmount = DatabaseUtil.getBalance(currentUser.getStudentId());
        if (currentBalanceAmount < paymentAmount) {
            showAlert("Error", "Insufficient balance.");
            return;
        }

        // Deduct the balance
        boolean success = DatabaseUtil.deductBalance(currentUser.getStudentId(), paymentAmount);
        if (success) {
            showAlert("Success", "Payment successful!");
            updateCurrentBalance(currentUser.getStudentId()); // Pass the studentId to update the displayed balance
        } else {
            showAlert("Error", "Payment failed. Please try again.");
        }
    }

    private void updateCurrentBalance(int studentId) {
        try {
            double updatedBalance = DatabaseUtil.getBalance(studentId);  // Fetch the new balance from the database
            currentBalance.setText(String.format("PHP %.2f", updatedBalance));  // Update the label with the new balance
        } catch (Exception e) {
            showAlert("Error", "Failed to update balance: " + e.getMessage());
        }
    }

    @FXML
    void confirmsTopUp(ActionEvent event) {
        try {
            String amountText = amountField.getText().trim();
            if (amountText.isEmpty()) {
                showAlert("Error", "Please enter a valid amount.");
                return;
            }
            double amount = Double.parseDouble(amountText);

            User currentUser = UserSession.getCurrentUser();
            if (currentUser == null) {
                showAlert("Error", "User is not logged in.");
                return;
            }

            // Set values to confirm pane
            banksName.setText(selectedBank);
            banksDate.setText(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            bankReceiver1.setText(currentUser.getFullName());
            bankReceiver2.setText(currentUser.getMobileNumber());
            bankReceiver3.setText(currentUser.getEmail());
            banksAmount.setText(String.format("₱ %.2f", amount));

            confirmTopsUp1.setText(String.format("TOP UP PHP %.2f", amount));;

            localBanks.setVisible(false);
            topUp.setVisible(false);
            topUpConfirm.setVisible(true);
            finishTopUp.setVisible(false);
        } catch (NumberFormatException e) {
            showAlert("Error", "Invalid amount. Please enter a valid number.");
        }
    }



    @FXML
    private void handleConfirmLogOut() {
        // Show confirmation pane when log out is clicked
        confirmationPane.setVisible(true);
    }
    @FXML
    private void handleCancelLogOut() {
        // Simply hide the confirmation pane without logging out
        confirmationPane.setVisible(false);
    }


    @FXML
    void setTopUpBtn(ActionEvent event) {
        try {
            User currentUser = UserSession.getCurrentUser();
            if (currentUser == null) {
                showAlert("Error", "User is not logged in.");
                return;
            }

            if (amountField == null) {
                showAlert("Error", "Amount field is not initialized.");
                return;
            }

            // Get the entered amount from the text field
            String amountText = amountField.getText().trim();
            if (amountText.isEmpty()) {
                showAlert("Error", "Please enter a valid amount.");
                return;
            }

            double amount = Double.parseDouble(amountText);
            if (amount <= 0) {
                showAlert("Error", "The amount must be greater than zero.");
                return;
            }

            // Update balance (assuming you have a `balance` variable)
            balance += amount;
            amountReceipt.setText(String.format("₱ %.2f", amount));
            bankName.setText(selectedBank);

            // Get full name, email, and mobile number for the receipt
            int studentId = currentUser.getStudentId();
            String fullName = DatabaseUtil.getFullNameByStudentId(studentId);
            if (fullName != null) {
                accountsName.setText(fullName);
            } else {
                accountsName.setText("Unknown User");
            }

            String email = currentUser.getEmail();
            String mobileNumber = currentUser.getMobileNumber();

            if (email != null && !email.isEmpty()) {
                emailsAcc.setText(email);
            } else {
                emailsAcc.setText("Email not available");
            }

            if (mobileNumber != null && !mobileNumber.isEmpty()) {
                contactsNo.setText(mobileNumber);
            } else {
                contactsNo.setText("Mobile number not available");
            }

            transDateRe.setText(banksDate.getText());
            refNoRe.setText(DatabaseUtil.generateReferenceNumber());

            amountField.clear();
            topUp.setVisible(false);
            localBanks.setVisible(false);
            finishTopUp.setVisible(true);

            showAlert("Success", "Top-up successful!");

            if (DatabaseUtil.updateBalance(currentUser.getStudentId(), amount)) {
                double updatedBalance = DatabaseUtil.getBalance(currentUser.getStudentId());
                currentBalance.setText(String.format("PHP %.2f", updatedBalance));

                String transactionType = "Top Up";
                String transactionDate = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                String refNo = "TR" + System.currentTimeMillis();
                String bankName = selectedBank != null ? selectedBank : "Unknown Bank";
                String accountName = currentUser != null ? currentUser.getFullName() : "Unknown Account";
                String contactNo = currentUser != null ? currentUser.getMobileNumber() : "Unknown Contact";

                boolean transactionInserted = DatabaseUtil.insertTransaction(
                        currentUser.getStudentId(),
                        amount,
                        selectedBank,
                        refNo
                );

                if (transactionInserted) {
                    addTransaction(
                            "Top Up",
                            transactionDate,
                            amount,
                            refNo,
                            selectedBank,
                            accountName,
                            contactNo,
                            currentUser.getFullName(),
                            currentUser.getMobileNumber(),
                            currentUser.getEmail()
                    );

                    String previousText = transactionHistoryTextArea.getText();
                    transactionHistoryTextArea.setText(previousText);
                } else {
                    showAlert("Error", "Failed to record transaction.");
                }

            } else {
                System.out.println("Failed to update balance.");
            }

        } catch (NumberFormatException e) {
            showAlert("Error", "Invalid input. Please enter a valid number.");
        } catch (Exception e) {
            showAlert("Error", "Something went wrong: " + e.getMessage());
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    void handlePay(MouseEvent event) {
        toggleVisibility(payStackPane);
        pay1.setVisible(true);
        pay2.setVisible(false);
        pay3.setVisible(false);
        pay4.setVisible(false);
    }

        private List<TransactionReceipt> recentTransactions = new ArrayList<>();

    public void addTransaction(String transactionType, String transactionDate, double amount, String refNo,
                               String bankName, String accountName, String contactNo, String payerName,
                               String payerContact, String payerEmail) {
        // Create a new TransactionReceipt object
        TransactionReceipt transaction = new TransactionReceipt(
                transactionType, transactionDate, amount, refNo,
                bankName, accountName, contactNo,
                payerName, payerContact, payerEmail
        );

        // Add the transaction to the list of recent transactions
        recentTransactions.add(transaction);

        // Display the transactions in the TextArea
        displayTransactions(recentTransactions);


    }


    public void displayRecentTransactions(List<TransactionReceipt> transactions) {
            transactionHistoryTextArea.setEditable(false);

            if (transactions.isEmpty()) {
                return;
            }

            StringBuilder transactionHistoryBuilder = new StringBuilder();
            for (TransactionReceipt transaction : transactions) {
                String transactionType = transaction.getTransactionType() != null ? transaction.getTransactionType().trim() : "Unknown Type";
                String transactionDate = transaction.getTransactionDate() != null ? transaction.getTransactionDate() : "Unknown Date";
                double amount = transaction.getAmount();
                String payerName = transaction.getPayerName() != null && !transaction.getPayerName().equals("N/A") ? transaction.getPayerName() : null;
                String payerContact = transaction.getPayerContact() != null && !transaction.getPayerContact().equals("N/A") ? transaction.getPayerContact() : null;
                String payerEmail = transaction.getPayerEmail() != null && !transaction.getPayerEmail().equals("N/A") ? transaction.getPayerEmail() : null;
                String referenceNumber = transaction.getReferenceNumber() != null ? transaction.getReferenceNumber() : "Unknown Reference";
                String bankName = transaction.getBankName() != null && !transaction.getBankName().equals("N/A") ? transaction.getBankName() : null;

                transactionHistoryBuilder.append(String.format("Type: %s\nDate: %s\nAmount: PHP %.2f\n", transactionType, transactionDate, amount));

                if (bankName != null) {
                    transactionHistoryBuilder.append(String.format("Bank: %s\n", bankName));
                }
                if (payerName != null) {
                    transactionHistoryBuilder.append(String.format("Payer: %s\n", payerName));
                }
                if (payerContact != null) {
                    transactionHistoryBuilder.append(String.format("Contact: %s\n", payerContact));
                }
                if (payerEmail != null) {
                    transactionHistoryBuilder.append(String.format("Email: %s\n", payerEmail));
                }

                transactionHistoryBuilder.append(String.format("Reference: %s\n--------------------------------------------\n", referenceNumber));
            }

            transactionHistoryTextArea.setText(transactionHistoryBuilder.toString());
            transactionHistoryTextArea.setScrollTop(Double.MAX_VALUE);
        }


    public void displayTransactions(List<TransactionReceipt> transactions) {
        if (transactions.isEmpty()) {
            return;
        }

        StringBuilder transactionHistoryBuilder = new StringBuilder();
        for (TransactionReceipt transaction : transactions) {
            transactionHistoryBuilder.append(String.format(
                    "Type: %s\nDate: %s\nAmount: PHP %.2f\nReference: %s\n--------------------------------------------\n",
                    transaction.getTransactionType(),
                    transaction.getTransactionDate(),
                    transaction.getAmount(),
                    transaction.getReferenceNumber()
            ));
        }

        transactionHistoryTextArea.setText(transactionHistoryBuilder.toString());
    }

    public void showFullReceipt(TransactionReceipt transaction) {
        refNoRe.setText(transaction.getReferenceNumber());
        transDateRe.setText(transaction.getTransactionDate());
        bankName.setText(transaction.getBankName());
        accountsName.setText(transaction.getAccountName());
        contactsNo.setText(transaction.getContactNo());
        emailsAcc.setText(transaction.getPayerEmail());
        amountReceipt.setText(String.format("PHP %.2f", transaction.getAmount()));
    }

    public void fetchAndDisplayTransactions(int userId) {
        String query = "SELECT transaction_type, transaction_date, amount, reference_number " +
                "FROM transactions WHERE user_id = ? ORDER BY transaction_date DESC";

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/um_wallet", "root", "admin123");
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            // Set the user ID in the query
            preparedStatement.setInt(1, userId);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                StringBuilder transactionHistoryBuilder = new StringBuilder();

                while (resultSet.next()) {
                    String transactionType = resultSet.getString("transaction_type");
                    String transactionDate = resultSet.getString("transaction_date");
                    double amount = resultSet.getDouble("amount");
                    String referenceNumber = resultSet.getString("reference_number");

                    // Append the transaction details in the specified format
                    transactionHistoryBuilder.append(String.format(
                            "Type: %s\nDate: %s\nAmount: PHP %.2f\nReference: %s\n--------------------------------------------\n",
                            transactionType, transactionDate, amount, referenceNumber
                    ));
                }

                // Update the TextArea with the fetched transactions
                transactionHistoryTextArea.setEditable(false); // Prevent editing
                transactionHistoryTextArea.setText(transactionHistoryBuilder.toString());
                transactionHistoryTextArea.setScrollTop(Double.MAX_VALUE); // Scroll to the bottom

            } catch (SQLException e) {
                e.printStackTrace();
                transactionHistoryTextArea.setText("Error fetching transactions.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            transactionHistoryTextArea.setText("Error connecting to the database.");
        }
    }


    @FXML
    void getTransactionHistory(ActionEvent event) {
        // Fetch the logged-in user's ID as a String and convert it to int
        String loggedInUserIdStr = UserSession.getCurrentUserID();

        if (loggedInUserIdStr != null) {
            int loggedInUserId = Integer.parseInt(loggedInUserIdStr); // Convert to int
            fetchAndDisplayTransactions(loggedInUserId); // Fetch and display the transactions
        } else {
            // Handle case where no user is logged in
            System.err.println("No user is logged in.");
        }
    }




    @FXML
    void handleQRCode(MouseEvent event) {
        toggleVisibility(qrStackPane);
        qr1.setVisible(true);
        payQR1.setVisible(false);
        receiveQR1.setVisible(false);

    }

    @FXML
    void handleInbox(MouseEvent event) {
        toggleVisibility(inboxStackPane);
        inbox1.setVisible(true);
    }

    @FXML
    void handleDashboard(MouseEvent event) {
        toggleVisibility(dashboardPane);
    }

    @FXML
    void handleSendMoney(MouseEvent event) {
        toggleVisibility(sendMoneyStackPane);
        send1.setVisible(true);
        send2.setVisible(false);
        send3.setVisible(false);

    }

    @FXML
    void handlePaymentHistory(MouseEvent event) {

        toggleVisibility(paymentHistoryStackPane);
    }


    @FXML
    void handleAdminSignUpButtonClick(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(LoginApp.class.getResource("AdminSignUp.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    void handleSignUpButtonClick(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(LoginApp.class.getResource("SignUp.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    void handleLogOut(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(LoginApp.class.getResource("Login.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    private void downloadReceipt(ActionEvent event) throws IOException {
        // Get the text from the transactionHistoryTextArea
        String content = transactionHistoryTextArea.getText();

        // Open a file chooser to let the user choose where to save the file
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
        File file = fileChooser.showSaveDialog(null);

        if (file != null) {
            // Write the text content to the file
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                writer.write(content);
                writer.flush();
            }

            // Show success alert
            showAlert(AlertType.INFORMATION, "Download Successful", "Transaction history has been saved.");
        }
    }




    @FXML
    private void paymentSendButtonClick() {

        String receiverID = receiverStudentID.getText().trim();
        String amountText = sendReceiverMoney.getText().trim();

        // Validate input fields
        if (receiverID.isEmpty() || amountText.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Input Error", "Please fill in all fields.");
            return;
        }

        try {
            double amount = Double.parseDouble(amountText);
            if (amount <= 0) {
                showAlert(Alert.AlertType.WARNING, "Input Error", "Enter a valid amount greater than zero.");
                return;
            }

            // Query database for receiver's details
            Connection conn = getConnection(); // Assuming a DatabaseUtil helper for connection
            PreparedStatement stmt = conn.prepareStatement(
                    "SELECT full_name, email, mobile_number FROM users WHERE student_id = ?"
            );
            stmt.setString(1, receiverID);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String receiverName = rs.getString("full_name");
                String receiverEmail = rs.getString("email");
                String receiverContact = rs.getString("mobile_number");

                // Transition to send2 and set receiver details
                accsName1.setText(UserSession.getCurrentUser().getFullName());
                accsNum1.setText(UserSession.getCurrentUser().getMobileNumber());
                accsEmail1.setText(UserSession.getCurrentUser().getEmail());
                receiversName.setText(receiverName);
                receiversEmail.setText(receiverEmail);
                receiversNum.setText(receiverContact);
                receiversAmount.setText(String.format("₱%.2f", amount));
                payDate2.setText(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

                paySend.setText(String.format("SEND PHP %.2f", amount));

                send1.setVisible(false);
                send2.setVisible(true);
                send3.setVisible(false);

            } else {
                showAlert(Alert.AlertType.ERROR, "Receiver Not Found", "No user found.");
            }

            conn.close();

        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.WARNING, "Invalid Input", "The amount must be a valid number.");
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Database Error", "An error occurred while accessing the database.");
            e.printStackTrace();
        }
    }

    @FXML
    private void backtoQr1(MouseEvent event){
        qr1.setVisible(true);
        payQR1.setVisible(false);
        receiveQR1.setVisible(false);
    }

    @FXML
    private void paymentConfirmButtonClick() {
        User currentUser = UserSession.getCurrentUser();
        if (currentUser == null) {
            Platform.runLater(() -> errorLabel.setText("User not logged in. Please log in to proceed."));
            return;
        }

        String currentUserID = UserSession.getCurrentUserID();
        String receiverID = receiverStudentID.getText().trim();
        String amountText = sendReceiverMoney.getText().trim();
        double amount;

        try {
            amount = Double.parseDouble(amountText);
        } catch (NumberFormatException e) {
            showAlert(AlertType.ERROR, "Invalid Input", "The amount entered is not valid.");
            return;
        }

        if (currentUserID == null || currentUserID.trim().isEmpty()) {
            showAlert(AlertType.ERROR, "Invalid User", "Invalid user ID.");
            return;
        }

        if (receiverID == null || receiverID.trim().isEmpty()) {
            showAlert(AlertType.ERROR, "Invalid Receiver", "Receiver ID cannot be empty.");
            return;
        }

        Connection conn = null;
        try {
            int senderID = Integer.parseInt(currentUserID);
            int receiversID = Integer.parseInt(receiverID);

            conn = getConnection();
            if (conn == null) {
                showAlert(AlertType.ERROR, "Database Error", "Failed to connect to the database.");
                return;
            }

            conn.setAutoCommit(false);

            // Check sender's balance
            PreparedStatement balanceCheckStmt = conn.prepareStatement("SELECT balance FROM users WHERE student_id = ?");
            balanceCheckStmt.setInt(1, senderID);
            ResultSet rs = balanceCheckStmt.executeQuery();

            double senderBalance = 0.0;
            if (rs.next()) {
                senderBalance = rs.getDouble("balance");
            } else {
                showAlert(AlertType.ERROR, "Error", "Sender account not found.");
                conn.rollback();
                return;
            }

            if (senderBalance < amount) {
                conn.rollback(); // Ensure the transaction is rolled back if balance is insufficient
                showAlert(AlertType.ERROR, "Insufficient Balance", "You do not have enough balance to complete this transaction.");
                Platform.runLater(() -> {
                    send1.setVisible(true);
                    send2.setVisible(false);
                    send3.setVisible(false);
                });
                return;
            }

            // Deduct from sender's balance
            PreparedStatement deductStmt = conn.prepareStatement(
                    "UPDATE users SET balance = balance - ? WHERE student_id = ?"
            );
            deductStmt.setDouble(1, amount);

            deductStmt.setInt(2, senderID);
            int senderUpdated = deductStmt.executeUpdate();

            if (senderUpdated == 0) {
                showAlert(AlertType.ERROR, "Error", "Failed to update sender's balance.");
                conn.rollback();
                return;
            }

            // Add to receiver's balance
            PreparedStatement addStmt = conn.prepareStatement(
                    "UPDATE users SET balance = balance + ? WHERE student_id = ?"
            );
            addStmt.setDouble(1, amount);
            addStmt.setInt(2, receiversID);
            int receiverUpdated = addStmt.executeUpdate();

            if (receiverUpdated == 0) {
                conn.rollback();
                showAlert(AlertType.ERROR, "Error", "Receiver not found.");
                return;
            }

            conn.commit();

            String referenceNumber = "UM" + System.currentTimeMillis();

            boolean transactionLogged = DatabaseUtil.insertTransaction1(
                    senderID, amount, "Money Transfer", referenceNumber,
                    receiversName.getText(), receiversNum.getText(), "UM Wallet", receiverID
            );

            if (transactionLogged) {
                // Update UI
                Platform.runLater(() -> {
                    send1.setVisible(false);
                    send2.setVisible(false);
                    send3.setVisible(true);

                    referenceNo11.setText(referenceNumber);
                    toAccount.setText(receiversName.getText());
                    toNumber.setText(receiversNum.getText());
                    toEmail.setText(receiversEmail.getText());
                    sendAmount.setText(String.format("₱%.2f", amount));
                    myAccount.setText(accsName1.getText());
                    myNumber.setText(accsNum1.getText());
                    myEmail.setText(accsEmail1.getText());
                    payDate11.setText(payDate2.getText());

                    Alert successAlert = new Alert(AlertType.INFORMATION);
                    successAlert.setTitle("Payment Successful");
                    successAlert.setHeaderText(null);
                    successAlert.setContentText("Your payment was successfully processed.");
                    successAlert.showAndWait();

                    addTransaction(
                            "Transfer",
                            LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")),
                            amount,
                            referenceNumber,
                            null,
                            receiversName.getText(),
                            receiversNum.getText(),
                            currentUser.getFullName(),
                            currentUser.getMobileNumber(),
                            currentUser.getEmail()
                    );

                });
            } else {
                showAlert(AlertType.ERROR, "Transaction Error", "Failed to log the transaction.");
                conn.rollback();
            }

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            showAlert(AlertType.ERROR, "Transaction Error", "Transaction failed.");
            e.printStackTrace();
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }




    @FXML
    private void showPay2() {
        // Save the recipient details entered in pay1
        String recipientName3 = recipientName.getText().trim();
        String recipientNumber3 = recipientNumber.getText().trim();

        // Check if recipient name or number is empty
        if (recipientName3.isEmpty() || recipientNumber3.isEmpty()) {
            showAlert("Error", "Recipient name and number are required!");
            return;
        }

        // Validate recipient number - should be exactly 11 digits
        if (!isValidRecipientNumber(recipientNumber3)) {
            showAlert("Error", "Recipient number should be exactly 11 digits.");
            return;
        }

        // Store the details for later use
        PaymentSession.setRecipientName(recipientName3);
        PaymentSession.setRecipientNumber(recipientNumber3);

        recipient.setText(PaymentSession.getRecipientName());

        // Navigate to pay2
        pay1.setVisible(false);
        pay2.setVisible(true);
        pay3.setVisible(false);
    }

    // Method to validate recipient number
    private boolean isValidRecipientNumber(String number) {
        // Check if number has exactly 11 digits and contains only digits
        return number.matches("\\d{11}");
    }

    @FXML
    private void backtoPay1(MouseEvent event) {
        pay2.setVisible(false);
        pay3.setVisible(false);
        pay1.setVisible(true);
        pay4.setVisible(false);
    }

    @FXML
    private void backtoPay2(MouseEvent event) {
        pay2.setVisible(true);
        pay3.setVisible(false);
        pay1.setVisible(false);
        pay4.setVisible(false);
    }

    @FXML
    private void backtoLocalBanks(MouseEvent event){
        localBanks.setVisible(true);
        topUp.setVisible(false);
        finishTopUp.setVisible(false);
        topUpConfirm.setVisible(false);
    }

    @FXML
    private void backtoTopUp(MouseEvent event){
        localBanks.setVisible(false);
        topUp.setVisible(true);
        finishTopUp.setVisible(false);
        topUpConfirm.setVisible(false);
    }

    @FXML
    private void backtosend1(MouseEvent event){
        send1.setVisible(true);
        send2.setVisible(false);
        send3.setVisible(false);
    }

    @FXML
    private void showPay3() {
        // Save the service type and amount entered in pay2
        String selectedService = servicesBox.getSelectionModel().getSelectedItem();
        String amountText = payAmount.getText().trim();

        if (selectedService == null || selectedService.isEmpty() || amountText.isEmpty()) {
            showAlert("Error", "Please select a service type and enter an amount!");
            return;
        }

        try {
            double amount = Double.parseDouble(amountText);
            if (amount <= 0) {
                showAlert("Error", "Amount must be greater than zero!");
                return;
            }

            // Store the details for later use
            PaymentSession.setServiceType(selectedService);
            PaymentSession.setAmount(amount);

            // Navigate to pay3
            pay2.setVisible(false);
            pay3.setVisible(true);
            pay1.setVisible(false);
            pay4.setVisible(false);


            // Populate pay3 with stored data
            recipientName1.setText(PaymentSession.getRecipientName());
            recipientNumber1.setText(PaymentSession.getRecipientNumber());
            payAmount1.setText(String.format("₱ %.2f", amount));
            serviceType.setText(selectedService);
            accsName.setText(UserSession.getCurrentUser().getFullName());
            accsNum.setText(UserSession.getCurrentUser().getMobileNumber());
            accsEmail.setText(UserSession.getCurrentUser().getEmail());
            payDate.setText(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

            payButton.setText(String.format("PAY PHP %.2f", amount));
        } catch (NumberFormatException e) {
            showAlert("Error", "Invalid amount! Please enter a valid number.");
        }
    }

    @FXML
    private void showPay4() {
        // Clear recipient fields for new transaction
        recipientName.clear();
        recipientNumber.clear();

        // Validate the payment amount before proceeding
        double paymentAmount;
        try {
            paymentAmount = Double.parseDouble(payAmount.getText().trim());
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Invalid payment amount.");
            return;
        }

        User currentUser = UserSession.getCurrentUser();
        if (currentUser == null) {
            showAlert(Alert.AlertType.ERROR, "Error", "User is not logged in.");
            return;
        }

        // Check if the user has sufficient balance
        double currentBalance1 = DatabaseUtil.getBalance(currentUser.getStudentId());
        if (currentBalance1 < paymentAmount) {
            showAlert(Alert.AlertType.ERROR, "Error", "Insufficient balance.");
            // Navigate back to pay2
            pay3.setVisible(false);
            pay4.setVisible(false);
            pay1.setVisible(false);
            pay2.setVisible(true);
            return;
        }

        // Deduct balance and proceed
        boolean success = DatabaseUtil.deductBalance(currentUser.getStudentId(), paymentAmount);
        if (success) {
            showAlert(Alert.AlertType.INFORMATION, "Payment Successful", "Your payment has been processed.");

            // Update balance and navigate to pay4
            double updatedBalance = DatabaseUtil.getBalance(currentUser.getStudentId());
            currentBalance.setText(String.format("PHP %.2f", updatedBalance));

            // Save the transaction and update receipt details
            PaymentSession.saveTransaction();
            String referenceNumber = PaymentSession.generateReferenceNumber();

            pay3.setVisible(false);
            pay4.setVisible(true);
            pay1.setVisible(false);
            pay2.setVisible(false);

            // Populate pay4 with receipt details
            accountsName1.setText(accsName.getText());
            contactsNo1.setText(accsNum.getText());
            emailsAcc1.setText(accsEmail.getText());
            amountPay.setText(payAmount1.getText());
            recipientName2.setText(recipientName1.getText());
            recipientNumber2.setText(recipientNumber1.getText());
            serviceType1.setText(serviceType.getText());
            referenceNo1.setText(referenceNumber);
            payDate1.setText(payDate.getText());

            // Add transaction to history
            addTransaction(
                    "Payment",
                    payDate1.getText(),
                    paymentAmount,
                    referenceNumber,
                    null,
                    recipientName2.getText(),
                    recipientNumber2.getText(),
                    currentUser.getFullName(),
                    currentUser.getMobileNumber(),
                    currentUser.getEmail()
            );

        } else {
            showAlert(Alert.AlertType.ERROR, "Payment Failed", "Payment could not be processed. Please try again.");
        }
    }


    public static List<TransactionReceipt> fetchTransactionsForUser(int userId) {
        List<TransactionReceipt> transactions = new ArrayList<>();
        // Updated query to fetch payer details as well
        String query = "SELECT t.transaction_type, t.transaction_date, t.amount, t.reference_number, t.bank_name, " +
                "t.recipient_name, t.recipient_number, u.account_name, u.contact_no, " +
                "t.payer_name, t.payer_contact, t.payer_email " +
                "FROM transactions t " +
                "JOIN users u ON t.user_id = u.user_id " +
                "WHERE t.user_id = ? ORDER BY t.transaction_date DESC";

        System.out.println("Fetching transactions for user with ID: " + userId);
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                // Retrieving the payer information from the result set
                String payerName = rs.getString("payer_name");
                payerName = (payerName != null) ? payerName : "Unknown Payer";  // Handle null values

                String payerContact = rs.getString("payer_contact");
                payerContact = (payerContact != null) ? payerContact : "Unknown Contact";  // Handle null values

                String payerEmail = rs.getString("payer_email");
                payerEmail = (payerEmail != null) ? payerEmail : "Unknown Email";  // Handle null values

                // Create the TransactionReceipt object with the retrieved data
                TransactionReceipt receipt = new TransactionReceipt(
                        rs.getString("transaction_type"),
                        rs.getString("transaction_date"),
                        rs.getDouble("amount"),
                        rs.getString("reference_number"),
                        rs.getString("bank_name"),
                        rs.getString("recipient_name"),
                        rs.getString("recipient_number"),
                        payerName,
                        payerContact,
                        payerEmail
                );
                transactions.add(receipt);
            }
        } catch (SQLException e) {
            System.err.println("Failed to fetch transactions: " + e.getMessage());
        }

        return transactions;
    }

    @FXML
    private void showQR1() {
        qr1.setVisible(true);
        payQR1.setVisible(false);
        receiveQR1.setVisible(false);
    }

    @FXML
    private void showPayQR1() {
        qr1.setVisible(false);
        payQR1.setVisible(true);
        receiveQR1.setVisible(false);
    }

    @FXML
    private void showReceiveQR1() {
        qr1.setVisible(false);
        payQR1.setVisible(false);
        receiveQR1.setVisible(true);
    }

    @FXML
    private void qrToPay2() {
        payQR1.setVisible(false);
        toggleVisibility(payStackPane);
        pay1.setVisible(false);
        pay2.setVisible(true);
        pay3.setVisible(false);
        pay4.setVisible(false);
    }

    private void toggleVisibility(javafx.scene.layout.Region region) {
        List<StackPane> panes = List.of(topUpStackPane, qrStackPane, inboxStackPane, sendMoneyStackPane,
                paymentHistoryStackPane, payStackPane, dashboardPane);
        panes.forEach(pane -> pane.setVisible(false));
        region.setVisible(true);
    }
}

