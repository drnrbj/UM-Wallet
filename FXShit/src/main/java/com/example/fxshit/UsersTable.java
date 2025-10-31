package com.example.fxshit;

import javafx.beans.property.*;

public class UsersTable {
    private final IntegerProperty id;
    private final IntegerProperty studentId;
    private final StringProperty fullName;
    private final StringProperty email;
    private final StringProperty mobileNumber;
    private final StringProperty createdAt;
    private final DoubleProperty balance;

    public UsersTable(int id, int studentId, String fullName, String email, String mobileNumber,
                String createdAt, double balance) {
        this.id = new SimpleIntegerProperty(id);
        this.studentId = new SimpleIntegerProperty(studentId);
        this.fullName = new SimpleStringProperty(fullName);
        this.email = new SimpleStringProperty(email);
        this.mobileNumber = new SimpleStringProperty(mobileNumber);
        this.createdAt = new SimpleStringProperty(createdAt);
        this.balance = new SimpleDoubleProperty(balance);
    }

    public IntegerProperty idProperty() { return id; }
    public IntegerProperty studentIdProperty() { return studentId; }
    public StringProperty fullNameProperty() { return fullName; }
    public StringProperty emailProperty() { return email; }
    public StringProperty mobileNumberProperty() { return mobileNumber; }
    public StringProperty createdAtProperty() { return createdAt; }
    public DoubleProperty balanceProperty() { return balance; }

}
