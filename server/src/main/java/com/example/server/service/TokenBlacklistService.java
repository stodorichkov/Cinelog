package com.example.server.service;

import java.util.Date;

public interface TokenBlacklistService {

    void blacklist(String token, Date expiresAt);

    boolean isBlacklisted(String token);
}
