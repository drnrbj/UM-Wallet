package com.example.fxshit;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class AdminController {
    @FXML
    private TableView<UsersTable> userTable;
    @FXML
    private TableColumn<UsersTable, Integer> idColumn4;
    @FXML
    private TableColumn<UsersTable, Integer> studentIdColumn4;
    @FXML
    private TableColumn<UsersTable, String> fullNameColumn4;
    @FXML
    private TableColumn<UsersTable, String> emailColumn4;
    @FXML
    private TableColumn<UsersTable, String> mobileNumberColumn4;
    @FXML
    private TableColumn<UsersTable, String> createdAtColumn4;
    @FXML
    private TableColumn<UsersTable, Double> balanceColumn4;
    @FXML
    private TableView<AdminsTable> adminTable;
    @FXML
    private TableColumn<AdminsTable, Integer> numIdColumn3;
    @FXML
    private TableColumn<AdminsTable, String> adminNameColumn3;
    @FXML
    private TableColumn<AdminsTable, Integer> adminIdColumn3;
    @FXML
    private TableColumn<AdminsTable, String> adminEmailColumn3;
    @FXML
    private TableColumn<AdminsTable, String> adminContactColumn3;
    @FXML
    private TableColumn<AdminsTable, String> adminCreatedAtColumn3;
    @FXML
    private TableColumn<AdminsTable, String> statusColumn3;
    private ObservableList<AdminsTable> adminList = FXCollections.observableArrayList();

    @FXML
    private Button loadAdminButton;
    @FXML
    private TableView<TransferTransaction> transferTable;
    @FXML
    private TableColumn<TransferTransaction, Integer> transactionIdColumn2;
    @FXML
    private TableColumn<TransferTransaction, String> referenceNumberColumn2;
    @FXML
    private TableColumn<TransferTransaction, String> transactionDateColumn2;
    @FXML
    private TableColumn<TransferTransaction, Double> amountColumn2;
    @FXML
    private TableColumn<TransferTransaction, String> serviceTypeColumn2;
    @FXML
    private TableColumn<TransferTransaction, String> recipientNameColumn2;
    @FXML
    private TableColumn<TransferTransaction, String> recipientNumberColumn2;
    @FXML
    private TableColumn<TransferTransaction, Integer> userIdColumn2;
    @FXML
    private TableColumn<TransferTransaction, String> fullNameColumn2;
    @FXML
    private ObservableList<TransferTransaction> transferTransactions = FXCollections.observableArrayList();
    @FXML
    private TableView<Transaction> topUpTable;
    @FXML
    private TableColumn<Transaction, Integer> transactionIdColumn;
    @FXML
    private TableColumn<Transaction, String> referenceNumberColumn;
    @FXML
    private TableColumn<Transaction, String> transactionDateColumn;
    @FXML
    private TableColumn<Transaction, Double> amountColumn;
    @FXML
    private TableColumn<Transaction, String> serviceTypeColumn;
    @FXML
    private TableColumn<Transaction, String> bankNameColumn;
    @FXML
    private TableColumn<Transaction, Integer> userIdColumn;
    @FXML
    private TableColumn<Transaction, String> fullNameColumn;
    @FXML
    private Button displayTopUpBtn;
    @FXML
    private TableView<PaymentTransaction> paymentTable;
    @FXML
    private TableColumn<PaymentTransaction, Integer> transactionIdColumn1;
    @FXML
    private TableColumn<PaymentTransaction, String> referenceNumberColumn1;
    @FXML
    private TableColumn<PaymentTransaction, String> transactionDateColumn1;
    @FXML
    private TableColumn<PaymentTransaction, Double> amountColumn1;
    @FXML
    private TableColumn<PaymentTransaction, String> serviceTypeColumn1;
    @FXML
    private TableColumn<PaymentTransaction, String> recipientNameColumn1;
    @FXML
    private TableColumn<PaymentTransaction, String> recipientNumberColumn1;
    @FXML
    private TableColumn<PaymentTransaction, Integer> userIdColumn1;
    @FXML
    private TableColumn<PaymentTransaction, String> fullNameColumn1;
    @FXML
    private Button displayPaymentBtn;

    @FXML
    private StackPane adminStackPane, studentStackPane, transactionStackPane;
    @FXML
    private Label logOutLabel;

    public void initialize() {
        //Users
        idColumn4.setCellValueFactory(cellData -> cellData.getValue().idProperty().asObject());
        studentIdColumn4.setCellValueFactory(cellData -> cellData.getValue().studentIdProperty().asObject());
        fullNameColumn4.setCellValueFactory(cellData -> cellData.getValue().fullNameProperty());
        emailColumn4.setCellValueFactory(cellData -> cellData.getValue().emailProperty());
        mobileNumberColumn4.setCellValueFactory(cellData -> cellData.getValue().mobileNumberProperty());
        createdAtColumn4.setCellValueFactory(cellData -> cellData.getValue().createdAtProperty());
        balanceColumn4.setCellValueFactory(cellData -> cellData.getValue().balanceProperty().asObject());

        //TopUp
        transactionIdColumn.setCellValueFactory(cellData -> cellData.getValue().transactionIdProperty().asObject());
        referenceNumberColumn.setCellValueFactory(cellData -> cellData.getValue().referenceNumberProperty());
        transactionDateColumn.setCellValueFactory(cellData -> cellData.getValue().transactionDateProperty());
        amountColumn.setCellValueFactory(cellData -> cellData.getValue().amountProperty().asObject());
        serviceTypeColumn.setCellValueFactory(cellData -> cellData.getValue().serviceTypeProperty());
        bankNameColumn.setCellValueFactory(cellData -> cellData.getValue().bankNameProperty());
        userIdColumn.setCellValueFactory(cellData -> cellData.getValue().userIdProperty().asObject());
        fullNameColumn.setCellValueFactory(cellData -> cellData.getValue().fullNameProperty());

        //Payment
        transactionIdColumn1.setCellValueFactory(cellData -> cellData.getValue().transactionIdProperty().asObject());
        referenceNumberColumn1.setCellValueFactory(cellData -> cellData.getValue().referenceNumberProperty());
        transactionDateColumn1.setCellValueFactory(cellData -> cellData.getValue().transactionDateProperty());
        amountColumn1.setCellValueFactory(cellData -> cellData.getValue().amountProperty().asObject());
        serviceTypeColumn1.setCellValueFactory(cellData -> cellData.getValue().serviceTypeProperty());
        recipientNameColumn1.setCellValueFactory(cellData -> cellData.getValue().recipientNameProperty());
        recipientNumberColumn1.setCellValueFactory(cellData -> cellData.getValue().recipientNumberProperty());
        userIdColumn1.setCellValueFactory(cellData -> cellData.getValue().userIdProperty().asObject());
        fullNameColumn1.setCellValueFactory(cellData -> cellData.getValue().fullNameProperty());

        //Transfer
        transactionIdColumn2.setCellValueFactory(cellData -> cellData.getValue().transactionIdProperty().asObject());
        referenceNumberColumn2.setCellValueFactory(cellData -> cellData.getValue().referenceNumberProperty());
        transactionDateColumn2.setCellValueFactory(cellData -> cellData.getValue().transactionDateProperty());
        amountColumn2.setCellValueFactory(cellData -> cellData.getValue().amountProperty().asObject());
        serviceTypeColumn2.setCellValueFactory(cellData -> cellData.getValue().serviceTypeProperty());
        recipientNameColumn2.setCellValueFactory(cellData -> cellData.getValue().recipientNameProperty());
        recipientNumberColumn2.setCellValueFactory(cellData -> cellData.getValue().recipientNumberProperty());
        userIdColumn2.setCellValueFactory(cellData -> cellData.getValue().userIdProperty().asObject());
        fullNameColumn2.setCellValueFactory(cellData -> cellData.getValue().fullNameProperty());

        //Admin
        numIdColumn3.setCellValueFactory(cellData -> cellData.getValue().numIdProperty().asObject());
        adminNameColumn3.setCellValueFactory(cellData -> cellData.getValue().adminNameProperty());
        adminIdColumn3.setCellValueFactory(cellData -> cellData.getValue().adminIdProperty().asObject());
        adminEmailColumn3.setCellValueFactory(cellData -> cellData.getValue().adminEmailProperty());
        adminContactColumn3.setCellValueFactory(cellData -> cellData.getValue().adminContactProperty());
        adminCreatedAtColumn3.setCellValueFactory(cellData -> cellData.getValue().adminCreatedAtProperty());
        statusColumn3.setCellValueFactory(cellData -> cellData.getValue().statusProperty());
    }


    @FXML
    private void handleDisplayTopUp() {
        loadTopUpTransactions();

    }

    @FXML
    private void handleDisplayPayment() {
        loadPaymentTransactions();
    }

    @FXML
    private void handleDisplayTransfer(){
        loadTransferTransactions();
    }

    @FXML
    private void handleDisplayAdmin() {
        loadAdminData(); // Load data when button is clicked
    }

    @FXML
    private void handleDisplayUsers() {
        loadUsers();
    }

    private void loadUsers() {
        String sql = "SELECT id, student_id, full_name, email, mobile_number, created_at, balance FROM users";

        ObservableList<UsersTable> userList = FXCollections.observableArrayList();

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                int studentId = rs.getInt("student_id");
                String fullName = rs.getString("full_name");
                String email = rs.getString("email");
                String mobileNumber = rs.getString("mobile_number");
                String createdAt = rs.getString("created_at");
                double balance = rs.getDouble("balance");

                userList.add(new UsersTable(id, studentId, fullName, email, mobileNumber, createdAt, balance));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        userTable.setItems(userList);
    }


    @FXML
    private void loadAdminData() {
        String sql = "SELECT num_id, admin_name, admin_id, admin_email, admin_contact, admin_created_at, status FROM admin";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            adminList.clear(); // Clear any existing data

            while (rs.next()) {
                int numId = rs.getInt("num_id");
                String adminName = rs.getString("admin_name");
                int adminId = rs.getInt("admin_id");
                String adminEmail = rs.getString("admin_email");
                String adminContact = rs.getString("admin_contact");
                String adminCreatedAt = rs.getString("admin_created_at");
                String status = rs.getString("status");

                adminList.add(new AdminsTable(numId, adminName, adminId, adminEmail, adminContact, adminCreatedAt, status));
            }

            adminTable.setItems(adminList); // Set the TableView data

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Method to load top-up transactions
    private void loadTopUpTransactions() {
        String sql = "SELECT t.transaction_id, t.reference_number, t.transaction_date, t.amount, t.service_type, " +
                "t.bank_name, t.user_id, u.full_name " +
                "FROM transactions t " +
                "JOIN users u ON t.user_id = u.student_id " +
                "WHERE t.transaction_type = 'Top Up'";

        ObservableList<Transaction> transactions = FXCollections.observableArrayList();

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                int transactionId = rs.getInt("transaction_id");
                String referenceNumber = rs.getString("reference_number");
                String transactionDate = rs.getString("transaction_date");
                double amount = rs.getDouble("amount");
                String serviceType = rs.getString("service_type");
                String bankName = rs.getString("bank_name");
                int userId = rs.getInt("user_id");
                String fullName = rs.getString("full_name");

                // Add transaction to the ObservableList
                transactions.add(new Transaction(transactionId, referenceNumber, transactionDate, amount,
                        serviceType, bankName, userId, fullName));
            }

            // Set the items for the TableView
            topUpTable.setItems(transactions);

        } catch (SQLException e) {
            showAlert("Error", "Failed to fetch top-up transactions: " + e.getMessage());
        }
    }

    private void loadPaymentTransactions() {
        String sql = "SELECT t.transaction_id, t.reference_number, t.transaction_date, t.amount, t.service_type, " +
                "t.recipient_name, t.recipient_number, t.user_id, u.full_name " +
                "FROM transactions t " +
                "JOIN users u ON t.user_id = u.student_id " +
                "WHERE t.transaction_type = 'Payment'";

        ObservableList<PaymentTransaction> transactions = FXCollections.observableArrayList();

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                int transactionId = rs.getInt("transaction_id");
                String referenceNumber = rs.getString("reference_number");
                String transactionDate = rs.getString("transaction_date");
                double amount = rs.getDouble("amount");
                String serviceType = rs.getString("service_type");
                String recipientName = rs.getString("recipient_name");
                String recipientNumber = rs.getString("recipient_number");
                int userId = rs.getInt("user_id");
                String fullName = rs.getString("full_name");

                // Add transaction to the ObservableList
                transactions.add(new PaymentTransaction(transactionId, referenceNumber, transactionDate, amount,
                        serviceType, recipientName, recipientNumber, userId, fullName));
            }

            // Set the items for the TableView
            paymentTable.setItems(transactions);

        } catch (SQLException e) {
            showAlert("Error", "Failed to fetch payment transactions: " + e.getMessage());
        }
    }

    private void loadTransferTransactions() {
        String sql = "SELECT t.transaction_id, t.reference_number, t.transaction_date, t.amount, t.service_type, " +
                "t.recipient_name, t.recipient_number, t.user_id, u.full_name " +
                "FROM transactions t " +
                "JOIN users u ON t.user_id = u.student_id " +
                "WHERE t.transaction_type = 'Transfer'";

        ObservableList<TransferTransaction> transferTransactions = FXCollections.observableArrayList();

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            System.out.println("Query executed successfully");

            while (rs.next()) {
                int transactionId = rs.getInt("transaction_id");
                String referenceNumber = rs.getString("reference_number");
                String transactionDate = rs.getString("transaction_date");
                double amount = rs.getDouble("amount");
                String serviceType = rs.getString("service_type");
                String recipientName = rs.getString("recipient_name");
                String recipientNumber = rs.getString("recipient_number");
                int userId = rs.getInt("user_id");
                String fullName = rs.getString("full_name");

                transferTransactions.add(new TransferTransaction(transactionId, referenceNumber, transactionDate, amount,
                        serviceType, recipientName, recipientNumber, userId, fullName));
            }

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Error executing SQL: " + e.getMessage());
        }

        transferTable.setItems(transferTransactions);
    }

    // Helper method to show alerts
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void handleUsersLabelClick() {
        showPane(studentStackPane);
    }

    @FXML
    private void handleAdminsLabelClick() {
        showPane(adminStackPane);
    }

    @FXML
    private void handleTransactionsLabelClick() {
        showPane(transactionStackPane);
    }

    @FXML
    private void handleLogOutLabelClick() {
        navigateToLogin();
    }

    private void showPane(StackPane stackPaneToShow) {
        adminStackPane.setVisible(false);
        studentStackPane.setVisible(false);
        transactionStackPane.setVisible(false);

        stackPaneToShow.setVisible(true);
    }

    private void navigateToLogin() {
        try {
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("Login.fxml"));
            javafx.scene.Parent loginRoot = loader.load();
            javafx.scene.Scene loginScene = new javafx.scene.Scene(loginRoot);

            javafx.stage.Stage currentStage = (javafx.stage.Stage) logOutLabel.getScene().getWindow();

            currentStage.setScene(loginScene);

            currentStage.centerOnScreen();

            currentStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
