package com.example.fxshit;

import java.sql.Timestamp;

public class Admin {
        private String adminName;
        private int adminId;
        private String adminEmail;
        private String adminContact;
        private String adminPass;
        private int numId;
        private Timestamp adminCreatedAt;

        public Admin(String adminName, int adminId, String adminEmail, String adminContact, String adminPass) {
            this.adminName = adminName;
            this.adminId = adminId;
            this.adminEmail = adminEmail;
            this.adminContact = adminContact;
            this.adminPass = adminPass;
        }

        public int getAdminId() {
            return adminId;
        }

        public String getAdminName() {
            return adminName;
        }

        public String getAdminPassword() {
            return adminPass;
        }

        public String getAdminEmail() {
            return adminEmail;
        }

        public String getAdminContact() {
            return adminContact;
        }

        public int getNumId() {
            return numId;
        }

        public Timestamp getAdminCreatedAt() {
            return adminCreatedAt;
        }

        public void setNumId(int numId) {
            this.numId = numId;
        }

        public void setAdminCreatedAt(Timestamp adminCreatedAt) {
            this.adminCreatedAt = adminCreatedAt;
        }
    }

