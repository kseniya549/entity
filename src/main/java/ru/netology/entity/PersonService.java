package ru.netology.entity;

import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PersonService {

    private final PersonRepository repository;


    public PersonService(PersonRepository repository) {
        this.repository = repository;
    }

    public List<Person> getPersonsByCity(String city) {
        return repository.findByCityOfLivingIgnoreCase(city);
    }
    public List<Person> getPersonByAgeLessThan(int age) {
        return repository.findByAgeLessThanOrderByAgeAsc(age);
    }
    public Optional<Person> getPersonByNameAndSurname(String name, String surname) {
        return repository.findByNameAndSurname(name, surname);
    }
    public List<Person> getAllPersons() {
        return repository.findAll();
    }
    public Optional<Person> getPersonById(Long id) {
        return repository.findById(id);
    }
    public Person addPerson(Person person) {
        return repository.save(person);
    }
    public void deletePerson(Long id) {
        repository.deleteById(id);
    }
    public long countPersons() {
        return repository.count();
    }





    @PostConstruct
    public void init() {
        if (repository.count() == 0) {
            repository.save(new Person(null, "Ivan", "Petrov", 25, "+79991112233", "Moscow"));
            repository.save(new Person(null, "Maria", "Ivanova", 30, "+79981122131", "Kazan"));
            repository.save(new Person(null, "Kseniya", "Gashchenko", 35, "+79648888549", "Astrakhan"));
            repository.save(new Person(null, "Elena", "Volkova", 39, "+79998887766", "Moscow"));
        }

    }
}
