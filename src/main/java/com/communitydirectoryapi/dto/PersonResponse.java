package com.communitydirectoryapi.dto;

public record PersonResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String profession
) {}
