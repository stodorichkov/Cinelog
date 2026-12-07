package com.example.server.model.payload.request;

import com.example.server.constant.ErrorMessages;
import com.example.server.constant.RegexConstants;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.util.Objects;

public record RegisterRequest(
    @NotBlank(message = ErrorMessages.FIELD_REQUIRED)
    @Pattern(regexp = RegexConstants.USERNAME_REGEX, message = ErrorMessages.INVALID_USERNAME)
    String username,

    @NotBlank(message = ErrorMessages.FIELD_REQUIRED)
    @Pattern(regexp = RegexConstants.PASSWORD_REGEX, message = ErrorMessages.INVALID_PASSWORD)
    String password,

    @NotBlank(message = ErrorMessages.FIELD_REQUIRED)
    String confirmPassword
) {
    @AssertTrue(message = ErrorMessages.PASSWORDS_DO_NOT_MATCH)
    public boolean isPasswordMatch() {
        return Objects.equals(password(), confirmPassword());
    }
}
