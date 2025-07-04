package com.communitydirectoryapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;

public record PersonRequest(
    @NotBlank(message = "firstname is required")
    String firstName,
    @NotBlank(message = "lastname is required")
    String lastName,
    @NotNull(message = "Birth date is required")
    LocalDate birthDate,
    @NotBlank(message = "email is required")
    @Email(regexp = "[a-z0-9._%+-]+@[a-z0-9.-]+\\.[a-z]{2,3}",
            flags = Pattern.Flag.CASE_INSENSITIVE)
    String email,
    @NotBlank(message = "profession is required")
    String profession
) {}
