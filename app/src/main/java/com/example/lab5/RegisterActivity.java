package com.example.lab5;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.lab5.ApiResponse;
import com.example.lab5.RetrofitClient;
import com.example.lab5.UserRequest;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegisterActivity extends AppCompatActivity {

    EditText etEmail, etUser, etPass;
    Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etEmail = findViewById(R.id.etRegEmail);
        etUser = findViewById(R.id.etRegUsername);
        etPass = findViewById(R.id.etRegPassword);
        btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email = etEmail.getText().toString().trim();
                String user = etUser.getText().toString().trim();
                String pass = etPass.getText().toString().trim();

                if (user.isEmpty() || pass.isEmpty() || email.isEmpty()) {
                    Toast.makeText(RegisterActivity.this, "Vui lòng nhập đủ thông tin!", Toast.LENGTH_SHORT).show();
                    return;
                }

                // 1. Băm mật khẩu trước khi gửi đi (Quan trọng)
                // Phải dùng đúng hàm HashUtils bạn đã viết
                String hashedPass = HashUtils.hashPassword(pass);

                // 2. Tạo gói tin Request để gửi lên Server
                // Constructor này nhận 3 tham số: email, username, password
                UserRequest requestData = new UserRequest(email, user, hashedPass);

                // 3. Gọi API đăng ký qua Retrofit
                RetrofitClient.getApiService().registerUser(requestData).enqueue(new Callback<ApiResponse>() {
                    @Override
                    public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                        // Xử lý khi Server phản hồi (có thể thành công hoặc thất bại)
                        if (response.isSuccessful() && response.body() != null) {
                            ApiResponse apiResponse = response.body();

                            if ("success".equals(apiResponse.getStatus())) {
                                // Đăng ký thành công -> Báo user và về màn hình Login
                                Toast.makeText(RegisterActivity.this, "Đăng ký thành công!", Toast.LENGTH_SHORT).show();
                                finish();
                            } else {
                                // Server báo lỗi (Ví dụ: Email đã tồn tại)
                                Toast.makeText(RegisterActivity.this, apiResponse.getMessage(), Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            // Lỗi HTTP (404, 500...)
                            Toast.makeText(RegisterActivity.this, "Lỗi Server hoặc Email đã tồn tại!", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<ApiResponse> call, Throwable t) {
                        // Lỗi kết nối (Mất mạng, Server chưa bật...)
                        Toast.makeText(RegisterActivity.this, "Lỗi kết nối: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }
}