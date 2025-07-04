package com.communitydirectoryapi.service;

import com.communitydirectoryapi.dto.PersonRequest;
import com.communitydirectoryapi.dto.PersonResponse;
import com.communitydirectoryapi.exception.PersonNotFoundException;
import com.communitydirectoryapi.model.Person;
import com.communitydirectoryapi.projection.PersonView;
import com.communitydirectoryapi.repository.PersonRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@AllArgsConstructor
@Service
public class PersonService {
    PersonRepository personRepository;

    public Person createPerson(PersonRequest dto) {
        Person person = new Person();
        person.setFirstName(dto.firstName());
        person.setLastName(dto.lastName());
        person.setBirthDate(dto.birthDate());
        person.setEmail(dto.email());
        person.setProfession(dto.profession());
        return personRepository.save(person);
    }

    public PersonResponse getPersonById(Long id) {
        return personRepository.findById(id)
                .map(person -> new PersonResponse(
                        person.getId(),
                        person.getFirstName(),
                        person.getLastName(),
                        person.getEmail(),
                        person.getProfession()
                ))
                .orElseThrow(() -> new PersonNotFoundException(id));
    }

    public Page<PersonView> getPeople(Pageable pageable) {
        return personRepository.findAllBy(pageable);
    }

    public PersonResponse updatePerson(Long id, PersonRequest updatedPerson) {
        Optional<Person> personOptional = personRepository.findById(id);
        Person person;
        if (personOptional.isPresent()) {
            person = personOptional.get();
        } else {
            throw new PersonNotFoundException(id);
        }
        return new PersonResponse(
                person.getId(),
                updatedPerson.firstName(),
                updatedPerson.lastName(),
                updatedPerson.email(),
                updatedPerson.profession()
        );
    }

    public void deletePerson(Long id) {
        personRepository.deleteById(id);
    }
}
