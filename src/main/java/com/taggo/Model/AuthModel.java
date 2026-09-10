package com.taggo.Model;

public class AuthModel {
    private static String email = "user@taggo.com";

    public AuthModel() {}

    public AuthModel(String email) {
        AuthModel.email = email;
    }

    public static String getEmail() {
        return email != null ? email : "user@taggo.com";
    }

    public static void setEmail(String email) {
        AuthModel.email = email;
    }
}
