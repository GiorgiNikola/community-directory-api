package com.communitydirectoryapi.dto;

public record AddressResponse(
        Long id,
        String city,
        String street,
        String zipCode,
        Long personId
) {
}
