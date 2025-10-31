package com.example.fxshit;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DatabaseUtil {
    private static final String URL = "jdbc:mysql://localhost:3306/um_wallet";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "admin123";

    public static Connection getConnection() {
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/um_wallet", "root", "admin123");
            System.out.println("Connection successful!");
            return conn;
        } catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    public static boolean insertAdmin(Admin admin) {
        String query = "INSERT INTO admin (admin_name, admin_id, admin_email, admin_contact, admin_password) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = getConnection(); PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, admin.getAdminName());
            stmt.setInt(2, admin.getAdminId());
            stmt.setString(3, admin.getAdminEmail());
            stmt.setString(4, admin.getAdminContact());
            stmt.setString(5, admin.getAdminPassword());
            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static Admin getAdminById(int adminId) {
        String query = "SELECT * FROM admin WHERE admin_id = ?";
        try (Connection connection = getConnection(); PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, adminId);
            ResultSet resultSet = stmt.executeQuery();
            if (resultSet.next()) {
                String passwordHash = resultSet.getString("admin_password");
                Admin admin = new Admin(
                        resultSet.getString("admin_name"),
                        resultSet.getInt("admin_id"),
                        resultSet.getString("admin_email"),
                        resultSet.getString("admin_contact"),
                        resultSet.getString("admin_password")
                );
                admin.setNumId(resultSet.getInt("num_id"));
                admin.setAdminCreatedAt(resultSet.getTimestamp("admin_created_at"));
                return admin;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }


    public static boolean insertUser(User user) {
        String query = "INSERT INTO users (full_name, student_id, email, mobile_number, password, password_hash) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, user.getFullName());
            stmt.setInt(2, user.getStudentId());
            stmt.setString(3, user.getEmail());
            stmt.setString(4, user.getMobileNumber());
            stmt.setString(5, user.getPassword());
            stmt.setString(6, user.getPasswordHash());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Insert failed: " + e.getMessage());
            return false;
        }
    }

    public static User getUserByStudentId(int studentId) {
        String query = "SELECT * FROM users WHERE student_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, studentId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                System.out.println("Found user with ID: " + studentId);
                return new User(
                        rs.getString("full_name"),
                        studentId,
                        rs.getString("email"),
                        rs.getString("mobile_number"),
                        rs.getString("password"),
                        rs.getString("password_hash"),
                        rs.getDouble("balance")
                );
            } else {
                System.out.println("No user found for student ID: " + studentId);
            }
        } catch (SQLException e) {
            System.err.println("Select user failed: " + e.getMessage());
        }
        return null;
    }

    public static String getFullNameByStudentId(int studentId) {
        String query = "SELECT full_name FROM users WHERE student_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, studentId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getString("full_name");
            }
        } catch (SQLException e) {
            System.err.println("Failed to fetch full name: " + e.getMessage());
        }
        return null;
    }

    public static boolean updateBalance(int studentId, double amount) {
        String query = "UPDATE users SET balance = balance + ? WHERE student_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setDouble(1, amount);
            stmt.setInt(2, studentId);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Balance update failed: " + e.getMessage());
            return false;
        }
    }

    public static boolean deductBalance(int studentId, double amount) {
        // First, check if the user has enough balance
        String checkQuery = "SELECT balance FROM users WHERE student_id = ?";
        try (Connection conn = getConnection(); PreparedStatement checkStmt = conn.prepareStatement(checkQuery)) {
            checkStmt.setInt(1, studentId);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                double currentBalance = rs.getDouble("balance");
                if (currentBalance < amount) {
                    System.err.println("Insufficient balance.");
                    return false;
                }
            } else {
                System.err.println("User not found.");
                return false;
            }
        } catch (SQLException e) {
            System.err.println("Failed to check balance: " + e.getMessage());
            return false;
        }

        String query = "UPDATE users SET balance = balance - ? WHERE student_id = ?";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setDouble(1, amount);
            stmt.setInt(2, studentId);
            int rowsUpdated = stmt.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            System.err.println("Balance deduction failed: " + e.getMessage());
            return false;
        }
    }

    public static double getBalance(int studentId) {
        String query = "SELECT balance FROM users WHERE student_id = ?";
        try (Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, studentId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getDouble("balance");
            }
        } catch (SQLException e) {
            System.err.println("Failed to get balance: " + e.getMessage());
        }
        return 0.00;
    }

    public static boolean insertTransaction(int studentId, double amount, String bankName, String referenceNumber) {
        String sql = "INSERT INTO transactions (transaction_type, service_type, amount, bank_name, user_id, transaction_date, reference_number) " +
                "VALUES ('Top Up', 'Top Up', ?, ?, ?, NOW(), ?)";

        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, amount);
            pstmt.setString(2, bankName != null ? bankName : "N/A");
            pstmt.setInt(3, studentId);
            pstmt.setString(4, referenceNumber);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    public static boolean insertTransaction1(
            int senderId, double amount, String serviceType, String referenceNumber,
            String recipientName, String recipientNumber, String bankName, String receiverId) {

        // If recipient name or number is NULL, replace with a default value
        if (recipientName == null || recipientName.isEmpty()) {
            recipientName = "Unknown Recipient";  // Fallback name if missing
        }
        if (recipientNumber == null || recipientNumber.isEmpty()) {
            recipientNumber = "Unknown Contact";  // Fallback contact if missing
        }

        // Insert into the transactions table
        try (Connection conn = getConnection()) {
            String query = "INSERT INTO transactions (reference_number, transaction_date, transaction_type, amount, service_type, recipient_name, recipient_number, bank_name, user_id) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setString(1, referenceNumber);
                stmt.setTimestamp(2, Timestamp.valueOf(LocalDateTime.now()));  // Current date and time
                stmt.setString(3, "Transfer");  // Transaction type for a transfer
                stmt.setDouble(4, amount);
                stmt.setString(5, serviceType);  // e.g., "UM Wallet"
                stmt.setString(6, recipientName);
                stmt.setString(7, recipientNumber);
                stmt.setString(8, bankName);  // UM Wallet or other service
                stmt.setInt(9, senderId);  // Sender's user ID

                int rowsAffected = stmt.executeUpdate();
                return rowsAffected > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    public static boolean userExists(int studentId) {
        String query = "SELECT id FROM users WHERE student_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, studentId);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.err.println("Error checking user existence: " + e.getMessage());
            return false;
        }
    }



    public static String generateReferenceNumber() {
        return "REF" + System.currentTimeMillis();
    }

    public static List<TransactionReceipt> getTransactionsByStudentId(int studentId) {
        List<TransactionReceipt> transactions = new ArrayList<>();
        String query = "SELECT transaction_type, transaction_date, amount, reference_number FROM transactions WHERE student_id = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, studentId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                TransactionReceipt transaction = new TransactionReceipt(
                        rs.getString("transaction_type"),
                        rs.getString("transaction_date"),
                        rs.getDouble("amount"),
                        rs.getString("reference_number"),
                        null, null, null, null, null, null
                );
                transactions.add(transaction);
            }
        } catch (SQLException e) {
            System.err.println("Failed to fetch transactions: " + e.getMessage());
        }

        return transactions;
    }

    public static boolean insertManualPayment(int userId, String recipientName, String recipientNumber, String serviceType, double amount) {
        String sql = "INSERT INTO transactions (transaction_type, amount, service_type, recipient_name, recipient_number, user_id, transaction_date, reference_number) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "Payment");
            pstmt.setDouble(2, amount);
            pstmt.setString(3, serviceType);
            pstmt.setString(4, recipientName);
            pstmt.setString(5, recipientNumber);
            pstmt.setInt(6, userId);
            pstmt.setTimestamp(7, Timestamp.valueOf(LocalDateTime.now()));
            pstmt.setString(8, generateReferenceNumber());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean updateBalanceAndLogTransaction(int userId, double amount, String bankName) {
        String updateBalanceQuery = "UPDATE users SET balance = balance + ? WHERE id = ?";
        String insertTransactionQuery = "INSERT INTO transactions (reference_number, transaction_type, amount, bank_name, user_id) VALUES (?, 'Top Up', ?, ?, ?)";

        try (Connection conn = getConnection()) {
            if (conn == null) throw new SQLException("Connection is null.");

            conn.setAutoCommit(false);

            try (PreparedStatement updateStmt = conn.prepareStatement(updateBalanceQuery);
                 PreparedStatement insertStmt = conn.prepareStatement(insertTransactionQuery)) {

                updateStmt.setDouble(1, amount);
                updateStmt.setInt(2, userId);
                if (updateStmt.executeUpdate() == 0) {
                    conn.rollback();
                    return false;
                }

                insertStmt.setString(1, generateReferenceNumber());
                insertStmt.setDouble(2, amount);
                insertStmt.setString(3, bankName);
                insertStmt.setInt(4, userId);
                insertStmt.executeUpdate();

                conn.commit();
                return true;

            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        } catch (SQLException e) {
            System.err.println("Transaction failed: " + e.getMessage());
            return false;
        }
    }

}
