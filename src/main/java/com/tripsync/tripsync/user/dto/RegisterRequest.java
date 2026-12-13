package com.tripsync.tripsync.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "Full Name is required")
        @Size(max = 100)
        String fullName,

        @NotBlank(message = "Email is required")
        @Size(max = 150)
        String email,
        @NotBlank(message = "Password is required")
        @Size(min = 8, max = 72)
        String password



) {
}
