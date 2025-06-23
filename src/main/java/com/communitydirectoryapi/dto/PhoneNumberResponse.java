package com.communitydirectoryapi.dto;

import com.communitydirectoryapi.model.PhoneType;

public record PhoneNumberResponse(
        Long id,
        String number,
        PhoneType phoneType,
        Long personId
) {
}
