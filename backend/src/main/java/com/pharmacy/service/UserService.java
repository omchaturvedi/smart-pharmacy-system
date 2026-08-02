package com.pharmacy.service;

import com.pharmacy.dto.LoginRequest;
import com.pharmacy.dto.LoginResponse;
import com.pharmacy.dto.RegisterRequest;
import com.pharmacy.model.User;

public interface UserService {
    User registerUser(RegisterRequest request);
    LoginResponse loginUser(LoginRequest request);
    User findById(Long id);
    User findByUsername(String username);
}
