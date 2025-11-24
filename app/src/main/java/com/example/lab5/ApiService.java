package com.example.lab5;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {
    @POST("/register")
    Call<ApiResponse> registerUser(@Body UserRequest request);

    @POST("/login")
    Call<ApiResponse> loginUser(@Body UserRequest request);
}