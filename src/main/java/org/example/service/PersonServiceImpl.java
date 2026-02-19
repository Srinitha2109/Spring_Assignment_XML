package org.example.service;

import org.example.dao.PersonDao;
import org.example.dao.PersonDaoImpl;
import org.example.entity.Person;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

//@Component
public class PersonServiceImpl implements PersonService {
    PersonDao personDao;

    public PersonServiceImpl(PersonDao personDao) {
        this.personDao = personDao;
    }

    @Override
    public List<Person> findAll() {
        return personDao.findAll();
    }

    @Override
    public void addPerson(Person p) {
        if(p == null || p.getFname() == null || p.getFname().isEmpty() || p.getLname() == null || p.getLname().isEmpty()) {
            System.out.println("Cannot add invalid values to database!!!");
            return;
        }
        personDao.addPerson(p);
    }

    @Override
    public Person findById(int id) {
        if(id <= 0) {
            System.out.println("Invalid id..");
            return null;
        }
        return personDao.findById(id);
    }

    @Override
    public Person findByNameContaining(String name) {
        if(name == null || name.isEmpty()) {
            System.out.println("Invalid name..");
            return null;
        }
        return personDao.findByNameContaining(name);
    }

    @Override
    public List<Person> findFnameBySortDesc() {
        return personDao.findFnameBySortDesc();
    }

    @Override
    public int existsById(int id) {
        if(id <= 0) {
            System.out.println("Invalid id..");
            return 0;
        }
        return personDao.existsById(id);
    }
}
