package com.example.lab5; // Giữ nguyên package của bạn

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.lab5.RetrofitClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {

    EditText etUser, etPass;
    Button btnLogin;
    TextView tvGoToRegister;
    SQLiteConnector db; // Khai báo Database

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Khởi tạo Database
        db = new SQLiteConnector(this);

        etUser = findViewById(R.id.etLoginUsername);
        etPass = findViewById(R.id.etLoginPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvGoToRegister = findViewById(R.id.tvGoToRegister);

        // Chuyển sang màn hình đăng ký
        tvGoToRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
                startActivity(intent);
            }
        });

        // Xử lý đăng nhập
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String inputUser = etUser.getText().toString().trim();
                String inputPass = etPass.getText().toString().trim();

                if(inputUser.isEmpty() || inputPass.isEmpty()){
                    Toast.makeText(LoginActivity.this, "Vui lòng nhập đầy đủ!", Toast.LENGTH_SHORT).show();
                    return;
                }
                String hashedInputPass = HashUtils.hashPassword(inputPass);
                // Kiểm tra trong Database
                // Gọi API
                UserRequest requestData = new UserRequest(inputUser, hashedInputPass);

                RetrofitClient.getApiService().loginUser(requestData).enqueue(new Callback<ApiResponse>() {
                    @Override
                    public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            ApiResponse apiResponse = response.body();
                            if ("success".equals(apiResponse.getStatus())) {
                                // Đăng nhập thành công
                                Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
                                intent.putExtra("TEN_USER", apiResponse.getUsername());
                                startActivity(intent);
                                finish();
                            } else {
                                Toast.makeText(LoginActivity.this, apiResponse.getMessage(), Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            Toast.makeText(LoginActivity.this, "Sai tai khoan hoac mat khau!", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<ApiResponse> call, Throwable t) {
                        Toast.makeText(LoginActivity.this, "Lỗi kết nối: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }
}