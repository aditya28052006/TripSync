package com.tripsync.tripsync.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AdminResetPasswordRequest(
        @NotBlank(message = "New pass is required")
        @Size(min = 8,max = 72,message = "pass must be between 8 and 72 characters")
        String newPassword
) {
}
