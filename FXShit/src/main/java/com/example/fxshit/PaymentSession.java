    package com.example.fxshit;
    
    import java.sql.Connection;
    import java.sql.PreparedStatement;
    import java.sql.SQLException;

    public class PaymentSession {
        private static String recipientName;
        private static String recipientNumber;
        private static String serviceType;
        private static double amount;

        public static void setRecipientName(String name) {
            recipientName = name;
        }

        public static String getRecipientName() {
            return recipientName;
        }

        public static void setRecipientNumber(String number) {
            recipientNumber = number;
        }

        public static String getRecipientNumber() {
            return recipientNumber;
        }

        public static void setServiceType(String type) {
            serviceType = type;
        }

        public static String getServiceType() {
            return serviceType;
        }

        public static void setAmount(double amt) {
            amount = amt;
        }

        public static double getAmount() {
            return amount;
        }

        public static String generateReferenceNumber() {
            return "REF" + System.currentTimeMillis();
        }

        public static void saveTransaction() {
            String sql = "INSERT INTO transactions (transaction_type, amount, service_type, recipient_name, recipient_number, user_id, transaction_date, reference_number) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            try (Connection conn = DatabaseUtil.getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {

                String referenceNumber = generateReferenceNumber(); // Ensure a reference number is generated

                pstmt.setString(1, "Payment");
                pstmt.setDouble(2, amount);
                pstmt.setString(3, serviceType);
                pstmt.setString(4, recipientName != null ? recipientName : "N/A");
                pstmt.setString(5, recipientNumber != null ? recipientNumber : "N/A");
                pstmt.setInt(6, UserSession.getCurrentUser().getStudentId());
                pstmt.setTimestamp(7, java.sql.Timestamp.valueOf(java.time.LocalDateTime.now()));
                pstmt.setString(8, referenceNumber); // Include reference number in the query

                pstmt.executeUpdate();
                System.out.println("Payment transaction saved successfully with reference number: " + referenceNumber);
            } catch (SQLException e) {
                e.printStackTrace();
                System.err.println("Failed to save transaction: " + e.getMessage());
            }
        }
    }
    
