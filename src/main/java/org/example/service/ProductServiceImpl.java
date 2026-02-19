package org.example.service;

import org.example.connection.ProductDbConnection;
import org.example.dao.ProductDao;
import org.example.dao.ProductDaoImpl;
import org.example.entity.Product;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

//@Component
public class ProductServiceImpl implements ProductService {
    ProductDao productDao;

    public ProductServiceImpl(ProductDao productDao) {
        this.productDao = productDao;
    }
    @Override
    public List<Product> findAll() {
        return productDao.findAll();
    }

    @Override
    public void addProduct(Product prod) {
        if(prod == null || prod.getpName() == null || prod.getpName().isEmpty() || prod.getBrand() == null || prod.getBrand().isEmpty()) {
            System.out.println("Cannot add invalid values to database!!!");
            return;
        }
        productDao.addProduct(prod);
    }

    @Override
    public void deleteProductById(int id) {
        if(id <= 0) {
            System.out.println("Invalid id provided");
            return;
        }
        productDao.deleteProductById(id);
    }

    @Override
    public List<Product> sortByProdNameDesc() {
        return productDao.sortByProdNameDesc();
    }

    @Override
    public List<Product> sortByCostDisc() {
        return productDao.sortByCostDisc();
    }

    @Override
    public List<Product> sortByDiscDesc() {
        return productDao.sortByDiscDesc();
    }

    @Override
    public List<Product> sortByRatingDisc() {
        return productDao.sortByRatingDisc();
    }

    @Override
    public List<Product> filterByName(String name) {
        if(name == null || name.isEmpty()) {
            System.out.println("Invalid name..");
            return new ArrayList<>();
        }
        return productDao.filterByName(name);
    }

    @Override
    public List<Product> filterByBrand(String brand) {
        if(brand == null || brand.isEmpty()) {
            System.out.println("Invalid brand ..");
            return new ArrayList<>();
        }
        return productDao.filterByBrand(brand);
    }

    @Override
    public List<Product> filterByCategory(String category) {
        if(category == null || category.isEmpty()) {
            System.out.println("Invalid category ..");
            return new ArrayList<>();
        }
        return productDao.filterByCategory(category);
    }

    @Override
    public List<Product> filterByCostRange(double minCost, double maxCost) {
        if(minCost < 0 || maxCost < 0 || minCost > maxCost) {
            System.out.println("Invalid cost range ..");
            return new ArrayList<>();
        }
        return productDao.filterByCostRange(minCost, maxCost);
    }
}
