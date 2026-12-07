package com.example.server.service;

import java.util.Date;

public interface JwtService {

    String generateToken(String username, String role);

    String extractUsername(String token);

    String extractRole(String token);

    Date extractExpiration(String token);

    boolean isTokenValid(String token);
}
