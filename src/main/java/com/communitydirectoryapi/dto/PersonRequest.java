package com.communitydirectoryapi.dto;

import java.time.LocalDate;

public record PersonRequest(
    String firstName,
    String lastName,
    LocalDate birthDate,
    String email,
    String profession
) {}
