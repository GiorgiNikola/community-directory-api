package com.communitydirectoryapi.controller;

import com.communitydirectoryapi.dto.AddressRequest;
import com.communitydirectoryapi.dto.AddressResponse;
import com.communitydirectoryapi.model.Address;
import com.communitydirectoryapi.service.AddressService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/addresses")
public class AddressController {

    private final AddressService addressService;

    @PostMapping
    public Address createAddress(@RequestBody AddressRequest request) {
        return addressService.createAddress(request);
    }

    @GetMapping("/by-city")
    public List<AddressResponse> getAddressesByCity(@RequestParam String city) {
        return addressService.getAddressesByCity(city);
    }

}
