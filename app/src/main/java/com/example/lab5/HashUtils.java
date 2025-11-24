package com.example.lab5;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class HashUtils {

    // Hàm nhận vào chuỗi (VD: "123456") trả về chuỗi đã băm SHA-256
    public static String hashPassword(String password) {
        try {
            // Chọn thuật toán SHA-256
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            // Băm chuỗi
            byte[] encodedhash = digest.digest(password.getBytes());

            // Chuyển kết quả từ dạng byte sang dạng Hex (chuỗi ký tự đọc được)
            StringBuilder hexString = new StringBuilder();
            for (byte b : encodedhash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();

        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }
}