package com.communitydirectoryapi.service;

import com.communitydirectoryapi.dto.AddressRequest;
import com.communitydirectoryapi.dto.AddressResponse;
import com.communitydirectoryapi.model.Address;
import com.communitydirectoryapi.model.Person;
import com.communitydirectoryapi.repository.AddressRepository;
import com.communitydirectoryapi.repository.PersonRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class AddressService {

    private final AddressRepository addressRepository;
    private final PersonRepository personRepository;

    public Address createAddress(AddressRequest request) {
        Person person = personRepository.findById(request.personId())
                .orElseThrow(() -> new RuntimeException("Person not found with id: " + request.personId()));

        Address address = new Address();
        address.setCity(request.city());
        address.setStreet(request.street());
        address.setZipCode(request.zipCode());
        address.setPerson(person);

        return addressRepository.save(address);
    }

    public List<AddressResponse> getAddressesByCity(String city) {
        return addressRepository.findByCityIgnoreCase(city).stream()
                .map(address -> new AddressResponse(
                        address.getId(),
                        address.getCity(),
                        address.getStreet(),
                        address.getZipCode(),
                        address.getPerson().getId()
                ))
                .toList();
    }
}
