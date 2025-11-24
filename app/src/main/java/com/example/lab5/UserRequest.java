package com.example.lab5;

public class UserRequest {
    private String email;
    private String username;
    private String password;

    public UserRequest(String email, String username, String password) {
        this.email = email;
        this.username = username;
        this.password = password;
    }
    // Constructor cho login (chỉ cần user/pass)
    public UserRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }
}