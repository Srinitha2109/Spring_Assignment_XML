package org.example.service;

import org.example.entity.Phone;

import java.util.List;

public interface PhoneService {
    List<Phone> findAll();
    void addPhone(Phone ph);
    Phone findPhoneById(int id);
    void deletePhoneById(int id);
    List<Phone> sortByNameDesc();
    List<Phone> sortByCostDesc();
    List<Phone> sortByPurchasedDate();
    List<Phone> sortByBrandDesc();
    List<Phone> filterByBrand(String brand);
    List<Phone> filterByName(String name);
}
