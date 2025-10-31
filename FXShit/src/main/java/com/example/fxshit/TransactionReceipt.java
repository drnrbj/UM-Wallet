package com.example.fxshit;

public class TransactionReceipt {
    private String transactionType;
    private String transactionDate;
    private double amount;
    private String referenceNumber;
    private String bankName;
    private String accountName;
    private String contactNo;
    private String payerName;
    private String payerContact;
    private String payerEmail;
    private int transactionId;
    private String recipientName;
    private String recipientNumber;
    private int studentId;

    public TransactionReceipt(String transactionType, String transactionDate, double amount, String referenceNumber,
                              String bankName, String recipientName, String recipientNumber,
                              String payerName, String payerContact, String payerEmail) {
        this.transactionType = transactionType;
        this.transactionDate = transactionDate;
        this.amount = amount;
        this.referenceNumber = referenceNumber;
        this.bankName = bankName;
        this.recipientName = recipientName;
        this.recipientNumber = recipientNumber;
        this.payerName = payerName;
        this.payerContact = payerContact;
        this.payerEmail = payerEmail;
    }
    public TransactionReceipt() {}

    public String getTransactionType() { return transactionType; }
    public String getTransactionDate() { return transactionDate; }
    public double getAmount() { return amount; }
    public String getReferenceNumber() { return referenceNumber; }
    public String getBankName() { return bankName != null ? bankName : "N/A"; }
    public String getAccountName() { return accountName != null ? accountName : "N/A"; }
    public String getContactNo() { return contactNo != null ? contactNo : "N/A"; }
    public String getPayerName() { return payerName != null ? payerName : "N/A"; }
    public String getPayerContact() { return payerContact != null ? payerContact : "N/A"; }
    public String getPayerEmail() { return payerEmail != null ? payerEmail : "N/A"; }
    public String getRecipientName() { return recipientName != null ? recipientName : "N/A"; }
    public String getRecipientNumber() { return recipientNumber != null ? recipientNumber : "N/A"; }
    public int getTransactionId() { return transactionId; }
    public int getStudentId() { return studentId; }

    public void setTransactionType(String transactionType) { this.transactionType = transactionType; }
    public void setTransactionDate(String transactionDate) { this.transactionDate = transactionDate; }
    public void setAmount(double amount) { this.amount = amount; }
    public void setReferenceNumber(String referenceNumber) { this.referenceNumber = referenceNumber; }
    public void setBankName(String bankName) { this.bankName = bankName; }
    public void setAccountName(String accountName) { this.accountName = accountName; }
    public void setContactNo(String contactNo) { this.contactNo = contactNo; }
    public void setPayerName(String payerName) { this.payerName = payerName; }
    public void setPayerContact(String payerContact) { this.payerContact = payerContact; }
    public void setPayerEmail(String payerEmail) { this.payerEmail = payerEmail; }
    public void setTransactionId(int transactionId) { this.transactionId = transactionId; }
    public void setRecipientName(String recipientName) { this.recipientName = recipientName; }
    public void setRecipientNumber(String recipientNumber) { this.recipientNumber = recipientNumber; }
    public void setStudentId(int studentId) { this.studentId = studentId; }
}
