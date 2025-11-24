package com.example.lab5; // LƯU Ý: Sửa tên "lab5" thành tên project thực tế của bạn

public class User {
    // Khai báo các biến (Fields) khớp với cột trong Database
    private int id;
    private String name;
    private String email;
    private String password;

    // 1. Constructor rỗng (Bắt buộc phải có vì SQLiteConnector dùng "new User()" trong hàm getAllUser)
    public User() {
    }

    // 2. Constructor đầy đủ (Để tiện khi tạo User mới đưa vào DB)
    public User(int id, String name, String email, String password) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    // Constructor không cần ID (Dùng khi tạo mới User để Insert, vì ID tự tăng)
    public User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    // --- Các hàm Getter và Setter (Bắt buộc để SQLiteConnector đọc/ghi dữ liệu) ---

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}