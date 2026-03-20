package ru.netology.entity;


import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
@Transactional
public class PersonRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public List<Person> getPersonsByCity(String city) {
        List<Person> allPersons = entityManager
                .createQuery("SELECT p FROM Person p", Person.class)
                .getResultList();
        return allPersons.stream()
                .filter(p -> p.getCityOfLiving() != null && p.getCityOfLiving().equalsIgnoreCase(city))
                .collect(Collectors.toList());
    }
    public void addPerson(Person person) {
        entityManager.persist(person);

    }
    public boolean hasData () {
        Long count = entityManager
                .createQuery("SELECT COUNT(p) FROM Person p", Long.class)
                .getSingleResult();
        return count > 0;

    }
}
