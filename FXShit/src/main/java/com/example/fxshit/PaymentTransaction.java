package com.example.fxshit;

import javafx.beans.property.*;

public class PaymentTransaction {
    private final IntegerProperty transactionId;
    private final StringProperty referenceNumber;
    private final StringProperty transactionDate;
    private final DoubleProperty amount;
    private final StringProperty serviceType;
    private final StringProperty recipientName;
    private final StringProperty recipientNumber;
    private final IntegerProperty userId;
    private final StringProperty fullName;

    public PaymentTransaction(int transactionId, String referenceNumber, String transactionDate, double amount,
                              String serviceType, String recipientName, String recipientNumber, int userId, String fullName) {
        this.transactionId = new SimpleIntegerProperty(transactionId);
        this.referenceNumber = new SimpleStringProperty(referenceNumber);
        this.transactionDate = new SimpleStringProperty(transactionDate);
        this.amount = new SimpleDoubleProperty(amount);
        this.serviceType = new SimpleStringProperty(serviceType);
        this.recipientName = new SimpleStringProperty(recipientName);
        this.recipientNumber = new SimpleStringProperty(recipientNumber);
        this.userId = new SimpleIntegerProperty(userId);
        this.fullName = new SimpleStringProperty(fullName);
    }

    public IntegerProperty transactionIdProperty() {
        return transactionId;
    }

    public StringProperty referenceNumberProperty() {
        return referenceNumber;
    }

    public StringProperty transactionDateProperty() {
        return transactionDate;
    }

    public DoubleProperty amountProperty() {
        return amount;
    }

    public StringProperty serviceTypeProperty() {
        return serviceType;
    }

    public StringProperty recipientNameProperty() {
        return recipientName;
    }

    public StringProperty recipientNumberProperty() {
        return recipientNumber;
    }

    public IntegerProperty userIdProperty() {
        return userId;
    }

    public StringProperty fullNameProperty() {
        return fullName;
    }
}
