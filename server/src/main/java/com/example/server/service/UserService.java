package com.example.server.service;

import com.example.server.model.payload.request.LoginRequest;
import com.example.server.model.payload.request.RegisterRequest;
import com.example.server.model.payload.request.UpdateUserRoleRequest;
import com.example.server.model.payload.response.LoginResponse;
import com.example.server.model.payload.response.UserResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {
    void register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

    void logout(String token);

    UserResponse getCurrentUser(String username);

    Page<UserResponse> getAllUsers(Pageable pageable);

    UserResponse getUserById(Long id);

    UserResponse updateUserRole(Long id, UpdateUserRoleRequest request);

    void deleteUser(Long id);
}
