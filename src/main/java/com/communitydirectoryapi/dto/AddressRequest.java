package com.communitydirectoryapi.dto;

public record AddressRequest(
        String city,
        String street,
        String zipCode,
        Long personId
) {
}
