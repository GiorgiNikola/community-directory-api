package com.communitydirectoryapi.controller;

import com.communitydirectoryapi.dto.PhoneNumberResponse;
import com.communitydirectoryapi.dto.PhoneRequest;
import com.communitydirectoryapi.model.PhoneType;
import com.communitydirectoryapi.service.PhoneNumberService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/phones")
public class PhoneNumberController {

    private final PhoneNumberService phoneService;

    @PostMapping
    public PhoneNumberResponse createPhone(@RequestBody PhoneRequest request) {
        return phoneService.createPhone(request);
    }

    @GetMapping("/by-type")
    public List<PhoneNumberResponse> getPhonesByType(@RequestParam String type) {
        return phoneService.getPhonesByType(PhoneType.valueOf(type.toUpperCase()));
    }
}
