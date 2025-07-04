package com.communitydirectoryapi.controller;

import com.communitydirectoryapi.dto.PersonRequest;
import com.communitydirectoryapi.dto.PersonResponse;
import com.communitydirectoryapi.exception.PersonNotFoundException;
import com.communitydirectoryapi.model.Person;
import com.communitydirectoryapi.projection.PersonView;
import com.communitydirectoryapi.service.PersonService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/people")
public class PersonController {
    PersonService personService;

    @GetMapping("/exception")
    public void throwsException(){
        throw new PersonNotFoundException(15L);
    }

    // PersonRequest dto has validations
    @PostMapping()
    public Person postPerson(@RequestBody @Valid PersonRequest person) {
        return personService.createPerson(person);
    }

    @GetMapping("/{id}")
    public PersonResponse findPersonById(@PathVariable(name = "id") Long id) {
        return personService.getPersonById(id);
    }

    @GetMapping()
    public List<PersonView> getAllPeople(@RequestParam int page) {
        return personService.getPeople(PageRequest.of(page, 5, Sort.Direction.ASC,"id")).getContent();
    }

    @PutMapping("/{id}")
    public PersonResponse updatePerson(@PathVariable(name = "id") Long id, @RequestBody @Valid PersonRequest person) {
        return personService.updatePerson(id, person);
    }

    @DeleteMapping("/{id}")
    public void deletePerson(@PathVariable(name = "id") Long id) {
        personService.deletePerson(id);
    }
}
