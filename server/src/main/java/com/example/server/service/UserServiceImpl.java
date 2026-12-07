package com.example.server.service;

import com.example.server.constant.ErrorMessages;
import com.example.server.exception.InvalidCredentialsException;
import com.example.server.exception.UserNotFoundException;
import com.example.server.exception.UsernameAlreadyExistsException;
import com.example.server.mapper.UserMapper;
import com.example.server.model.entity.Role;
import com.example.server.model.entity.User;
import com.example.server.model.payload.request.LoginRequest;
import com.example.server.model.payload.request.RegisterRequest;
import com.example.server.model.payload.request.UpdateUserRoleRequest;
import com.example.server.model.payload.response.LoginResponse;
import com.example.server.model.payload.response.UserResponse;
import com.example.server.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final TokenBlacklistService tokenBlacklistService;
    private final UserMapper userMapper;

    @Override
    public void register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new UsernameAlreadyExistsException(ErrorMessages.USERNAME_ALREADY_TAKEN);
        }

        final var user = new User();
        user.setUsername(request.username());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole(Role.CLIENT);

        userRepository.save(user);
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        final var user = userRepository.findByUsername(request.username())
                .orElseThrow(() -> new InvalidCredentialsException(ErrorMessages.INVALID_CREDENTIALS));

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new InvalidCredentialsException(ErrorMessages.INVALID_CREDENTIALS);
        }

        final var token = jwtService.generateToken(user.getUsername(), user.getRole().name());
        return new LoginResponse(token);
    }

    @Override
    public void logout(String token) {
        tokenBlacklistService.blacklist(token, jwtService.extractExpiration(token));
    }

    @Override
    public UserResponse getCurrentUser(String username) {
        final var user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException(ErrorMessages.USER_NOT_FOUND));

        return userMapper.toResponse(user);
    }

    @Override
    public Page<UserResponse> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable).map(userMapper::toResponse);
    }

    @Override
    public UserResponse getUserById(Long id) {
        final var user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(ErrorMessages.USER_NOT_FOUND));

        return userMapper.toResponse(user);
    }

    @Override
    public UserResponse updateUserRole(Long id, UpdateUserRoleRequest request) {
        final var user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(ErrorMessages.USER_NOT_FOUND));

        user.setRole(request.role());

        return userMapper.toResponse(userRepository.save(user));
    }

    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new UserNotFoundException(ErrorMessages.USER_NOT_FOUND);
        }

        userRepository.deleteById(id);
    }
}
