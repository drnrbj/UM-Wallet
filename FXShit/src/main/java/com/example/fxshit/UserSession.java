package com.example.fxshit;

public class UserSession {
    private static User currentUser;
    private static String currentUserID;

    public static User getCurrentUser() {
        return currentUser;
    }

    public static void setCurrentUser(User user) {
        currentUser = user;
        currentUserID = String.valueOf(user.getStudentId());
    }

    public static String getCurrentUserID() {
        return currentUserID;
    }
}


