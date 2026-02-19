package org.example.service;
import org.example.connection.PhoneDbConnection;
import org.example.dao.PhoneDao;
import org.example.dao.PhoneDaoImpl;
import org.example.entity.Phone;
import org.springframework.stereotype.Component;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

//@Component
public class PhoneServiceImpl implements PhoneService {
    PhoneDao phoneDao;

    public PhoneServiceImpl(PhoneDao phoneDao) {
        this.phoneDao = phoneDao;
    }
    @Override
    public List<Phone> findAll() {
        return phoneDao.findAll();
    }

    @Override
    public void addPhone(Phone p) {
        if(p == null || p.getName() == null || p.getName().isEmpty() || p.getBrand() == null || p.getBrand().isEmpty()) {
            System.out.println("Cannot add invalid values to database!!!");
            return;
        }
        phoneDao.addPhone(p);
    }


    @Override
    public void deletePhoneById(int id){
        if(id <= 0) {
            System.out.println("Invalid id provided");
            return;
        }
        phoneDao.deletePhoneById(id);
    }

    @Override
    public Phone findPhoneById(int id) {
        Phone p = null;
        if (id > 0)
            p = phoneDao.findPhoneById(id);
        else
            System.out.println("Invalid id provided");
        if (p == null) {
            System.out.println("No phone exists with given id!!!");
        }
        return p;
    }

    @Override
    public List<Phone> sortByNameDesc() {
        return phoneDao.sortByNameDesc();
    }

    @Override
    public List<Phone> sortByCostDesc() {
        return phoneDao.sortByCostDesc();
    }

    @Override
    public List<Phone> sortByPurchasedDate() {
        return phoneDao.sortByPurchasedDate();
    }

    @Override
    public List<Phone> sortByBrandDesc() {
        return phoneDao.sortByBrandDesc();
    }

    @Override
    public List<Phone> filterByBrand(String brand) {
        if(brand == null || brand.isEmpty()) {
            System.out.println("Invalid brand provided");
            return new ArrayList<>();
        }
        return phoneDao.filterByBrand(brand);
    }

    @Override
    public List<Phone> filterByName(String name) {
        if(name == null || name.isEmpty()) {
            System.out.println("Invalid name provided");
            return new ArrayList<>();
        }
        return phoneDao.filterByName(name);
    }
}
