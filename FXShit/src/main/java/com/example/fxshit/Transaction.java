package com.example.fxshit;

import javafx.beans.property.*;

public class Transaction {
    private final IntegerProperty transactionId;
    private final StringProperty referenceNumber;
    private final StringProperty transactionDate;
    private final DoubleProperty amount;
    private final StringProperty serviceType;
    private final StringProperty bankName;
    private final IntegerProperty userId;
    private final StringProperty fullName;

    public Transaction(int transactionId, String referenceNumber, String transactionDate, double amount,
                       String serviceType, String bankName, int userId, String fullName) {
        this.transactionId = new SimpleIntegerProperty(transactionId);
        this.referenceNumber = new SimpleStringProperty(referenceNumber);
        this.transactionDate = new SimpleStringProperty(transactionDate);
        this.amount = new SimpleDoubleProperty(amount);
        this.serviceType = new SimpleStringProperty(serviceType);
        this.bankName = new SimpleStringProperty(bankName);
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

    public StringProperty bankNameProperty() {
        return bankName;
    }

    public IntegerProperty userIdProperty() {
        return userId;
    }

    public StringProperty fullNameProperty() {
        return fullName;
    }
}
