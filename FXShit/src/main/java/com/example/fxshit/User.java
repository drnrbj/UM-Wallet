package com.example.fxshit;

public class User {
    private int studentId;
    private String email;
    private String mobileNumber;
    private String password;
    private String fullName;
    private String passwordHash;
    private double balance;

    // Constructor
    public User(String fullName, int studentId, String email, String mobileNumber, String password, String passwordHash, double balance) {
        this.fullName = fullName;
        this.studentId = studentId;
        this.email = email;
        this.mobileNumber = mobileNumber;
        this.password = password;
        this.passwordHash = passwordHash;
        this.balance = balance;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
