package com.communitydirectoryapi.service;

import com.communitydirectoryapi.dto.PersonRequest;
import com.communitydirectoryapi.dto.PersonResponse;
import com.communitydirectoryapi.model.Person;
import com.communitydirectoryapi.projection.PersonView;
import com.communitydirectoryapi.repository.PersonRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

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
                .orElse(null);
    }

    public Page<PersonView> getPeople(Pageable pageable) {
        return personRepository.findAllBy(pageable);
    }

    public PersonResponse updatePerson(Long id, PersonRequest updatedPerson) {
        Person person = personRepository.findById(id)
                .map(person1 -> {
                    person1.setFirstName(updatedPerson.firstName());
                    person1.setLastName(updatedPerson.lastName());
                    person1.setBirthDate(updatedPerson.birthDate());
                    person1.setEmail(updatedPerson.email());
                    person1.setProfession(updatedPerson.profession());
                    return personRepository.save(person1);
                })
                .orElse(null);
        return new PersonResponse(
                person.getId(),
                person.getFirstName(),
                person.getLastName(),
                person.getEmail(),
                person.getProfession()
        );
    }

    public void deletePerson(Long id) {
        personRepository.deleteById(id);
    }
}
