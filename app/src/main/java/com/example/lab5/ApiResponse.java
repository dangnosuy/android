package com.example.lab5;

public class ApiResponse {
    private String status;
    private String message;
    private String username; // Dùng cho lúc login thành công

    public String getStatus() { return status; }
    public String getMessage() { return message; }
    public String getUsername() { return username; }
}