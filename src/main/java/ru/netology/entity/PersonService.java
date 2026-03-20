package ru.netology.entity;

import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class PersonService {

    private final PersonRepository repository;


    public PersonService(PersonRepository repository) {
        this.repository = repository;
    }

    public List<Person> getPersonsByCity(String city) {
        return repository.getPersonsByCity(city);
    }
    @PostConstruct
    public void init() {
        if (repository.getPersonsByCity("Moscow").isEmpty()) {
            repository.addPerson(new Person(null, "Ivan", "Petrov", 25, "+79991112233", "Moscow"));
            repository.addPerson(new Person(null, "Maria", "Ivanova", 30, "+79981122131", "Kazan"));
            repository.addPerson(new Person(null, "Kseniya", "Gashchenko", 35, "+79648888549", "Astrakhan"));
        }

    }
}
