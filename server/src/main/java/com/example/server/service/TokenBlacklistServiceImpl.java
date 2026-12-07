package com.example.server.service;

import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;

@Service
public class TokenBlacklistServiceImpl implements TokenBlacklistService {

    private final Map<String, Date> blacklistedTokens = new ConcurrentHashMap<>();

    @Override
    public void blacklist(String token, Date expiresAt) {
        purgeExpired();
        blacklistedTokens.put(token, expiresAt);
    }

    @Override
    public boolean isBlacklisted(String token) {
        return blacklistedTokens.containsKey(token);
    }

    private void purgeExpired() {
        final Date now = new Date();
        blacklistedTokens.values().removeIf(expiresAt -> expiresAt.before(now));
    }
}
