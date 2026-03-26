package ru.netology.entity;

import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/persons")
public class PersonController {
    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping("/by-city")
    public List<Person> getByCity(@RequestParam String city) {
        return personService.getPersonsByCity(city);
    }
    @GetMapping("/by-age")
    public List<Person> getByAgeLessThan(@RequestParam int age) {
        return personService.getPersonByAgeLessThan(age);
    }
    @GetMapping("/by-name-surname")
    public ResponseEntity<Person> getByNameAndSurname(@RequestParam String name, @RequestParam String surname) {

        Optional<Person> person = personService.getPersonByNameAndSurname(name, surname);

        return person
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @GetMapping
    public List<Person> getAll() {
        return personService.getAllPersons();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Person> getById(@PathVariable Long id) {
        return personService.getPersonById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PostMapping
    public Person addPerson(@RequestBody Person person) {
        return personService.addPerson(person);
    }


    @DeleteMapping("/{id}")
    public void deletePerson(@PathVariable Long id) {
        personService.deletePerson(id);
    }

    @GetMapping("/count")
    public long count() {
        return personService.countPersons();
    }

}
