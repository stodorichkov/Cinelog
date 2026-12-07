package com.example.server.constant;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ErrorMessages {
    public static final String PASSWORDS_DO_NOT_MATCH = "Passwords do not match";
    public static final String USERNAME_ALREADY_TAKEN = "Username is already taken";

    public static final String INVALID_USERNAME =
            "Username must start with a letter and contain only letters, digits, underscores or dots";
    public static final String INVALID_PASSWORD =
            "Password must contain at least one digit, one lowercase letter, one uppercase letter, one special character (@#$%^&+=) and no whitespace";

    public static final String FIELD_REQUIRED = "Field must not be empty";
    public static final String INVALID_CREDENTIALS = "Invalid username or password";
    public static final String USER_NOT_FOUND = "User not found";
    public static final String MOVIE_NOT_FOUND = "Movie not found";

    public static final String INVALID_RELEASE_YEAR = "Release year must be a positive number";
    public static final String INVALID_DURATION = "Duration must be a positive number";

    public static final String MOVIE_ALREADY_IN_LIST = "Movie is already in this list";
    public static final String MOVIE_NOT_IN_LIST = "Movie is not in this list";
}
