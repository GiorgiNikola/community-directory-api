package com.communitydirectoryapi.dto;

import com.communitydirectoryapi.model.PhoneType;

public record PhoneRequest(
        String number,
        PhoneType phoneType,
        Long personId
) {
}
