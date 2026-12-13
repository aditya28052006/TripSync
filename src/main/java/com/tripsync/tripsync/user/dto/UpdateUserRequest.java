package com.tripsync.tripsync.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateUserRequest(
        @NotBlank(message = "Full Name is Required")
        @Size(max = 100)
        String fullName,
        @NotBlank(message = "Invalid Email format")
        @Size(max = 150)
        String email
) {
}
