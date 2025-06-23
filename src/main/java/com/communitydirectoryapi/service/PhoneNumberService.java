package com.communitydirectoryapi.service;

import com.communitydirectoryapi.dto.PhoneNumberResponse;
import com.communitydirectoryapi.dto.PhoneRequest;
import com.communitydirectoryapi.model.Person;
import com.communitydirectoryapi.model.PhoneNumber;
import com.communitydirectoryapi.model.PhoneType;
import com.communitydirectoryapi.repository.PersonRepository;
import com.communitydirectoryapi.repository.PhoneNumberRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class PhoneNumberService {

    private final PhoneNumberRepository phoneRepository;
    private final PersonRepository personRepository;

    public PhoneNumberResponse createPhone(PhoneRequest request) {
        Person person = personRepository.findById(request.personId())
                .orElseThrow(() -> new RuntimeException("Person not found with id: " + request.personId()));

        PhoneNumber phone = new PhoneNumber();
        phone.setNumber(request.number());
        phone.setPhoneType(request.phoneType());
        phone.setPerson(person);

        PhoneNumber phoneNumber = phoneRepository.save(phone);
        return new PhoneNumberResponse(phoneNumber.getId(),
                phoneNumber.getNumber(),
                phoneNumber.getPhoneType(),
                phoneNumber.getPerson().getId());
    }

    public List<PhoneNumberResponse> getPhonesByType(PhoneType type) {
        return phoneRepository.findByPhoneType(type).stream()
                .map(phone -> new PhoneNumberResponse(
                        phone.getId(),
                        phone.getNumber(),
                        phone.getPhoneType(),
                        phone.getPerson().getId()
                ))
                .toList();
    }
}
