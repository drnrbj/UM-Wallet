package com.example.fxshit;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class AdminsTable {
    private final IntegerProperty numId;
    private final StringProperty adminName;
    private final IntegerProperty adminId;
    private final StringProperty adminEmail;
    private final StringProperty adminContact;
    private final StringProperty adminCreatedAt;
    private final StringProperty status;

    // Constructor
    public AdminsTable(int numId, String adminName, int adminId, String adminEmail, String adminContact,
                 String adminCreatedAt, String status) {
        this.numId = new SimpleIntegerProperty(numId);
        this.adminName = new SimpleStringProperty(adminName);
        this.adminId = new SimpleIntegerProperty(adminId);
        this.adminEmail = new SimpleStringProperty(adminEmail);
        this.adminContact = new SimpleStringProperty(adminContact);
        this.adminCreatedAt = new SimpleStringProperty(adminCreatedAt);
        this.status = new SimpleStringProperty(status);
    }


    // Getters and Setters
    public IntegerProperty numIdProperty() { return numId; }
    public StringProperty adminNameProperty() { return adminName; }
    public IntegerProperty adminIdProperty() { return adminId; }
    public StringProperty adminEmailProperty() { return adminEmail; }
    public StringProperty adminContactProperty() { return adminContact; }
    public StringProperty adminCreatedAtProperty() { return adminCreatedAt; }
    public StringProperty statusProperty() { return status; }
}