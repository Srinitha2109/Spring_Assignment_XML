package org.example.service;

import org.example.entity.Person;
import java.util.List;

public interface PersonService {
    List<Person> findAll();
    void addPerson(Person p);
    Person findById(int id);
    Person findByNameContaining(String name);
    List<Person> findFnameBySortDesc();
    int existsById(int id);
}
