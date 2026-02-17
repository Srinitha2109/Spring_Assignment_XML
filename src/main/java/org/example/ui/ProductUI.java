package org.example.ui;

import org.example.entity.Product;
import org.example.service.ProductService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import java.util.List;
import java.util.Scanner;

public class ProductUI {
    public static void main(String[] args) {
        ApplicationContext cxt = new ClassPathXmlApplicationContext("applicationContext.xml");
        ProductService productService = cxt.getBean(ProductService.class);
        Scanner sc = new Scanner(System.in);
        
        while(true) {
            System.out.println("\n1. Add Product\n2. Find All\n3. Delete By Id\n4. Sort By Name Desc\n5. Sort By Cost Desc\n6. Sort By Discount Desc\n7. Sort By Rating Desc\n8. Filter By Name\n9. Filter By Brand\n10. Filter By Category\n11. Filter By Cost Range\n0. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            
            switch(choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter brand: ");
                    String brand = sc.nextLine();
                    System.out.print("Enter cost: ");
                    double cost = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter category: ");
                    String category = sc.nextLine();
                    System.out.print("Enter discount percentage: ");
                    float disPerc = sc.nextFloat();
                    System.out.print("Enter rating: ");
                    float rating = sc.nextFloat();
                    sc.nextLine();
                    productService.addProduct(new Product(name, brand, cost, category, disPerc, rating));
                    break;
                case 2:
                    List<Product> products = productService.findAll();
                    products.forEach(System.out::println);
                    break;
                case 3:
                    System.out.print("Enter id: ");
                    productService.deleteProductById(sc.nextInt());
                    sc.nextLine();
                    break;
                case 4:
                    productService.sortByProdNameDesc().forEach(System.out::println);
                    break;
                case 5:
                    productService.sortByCostDisc().forEach(System.out::println);
                    break;
                case 6:
                    productService.sortByDiscDesc().forEach(System.out::println);
                    break;
                case 7:
                    productService.sortByRatingDisc().forEach(System.out::println);
                    break;
                case 8:
                    System.out.print("Enter name: ");
                    productService.filterByName(sc.nextLine()).forEach(System.out::println);
                    break;
                case 9:
                    System.out.print("Enter brand: ");
                    productService.filterByBrand(sc.nextLine()).forEach(System.out::println);
                    break;
                case 10:
                    System.out.print("Enter category: ");
                    productService.filterByCategory(sc.nextLine()).forEach(System.out::println);
                    break;
                case 11:
                    System.out.print("Enter min cost: ");
                    double minCost = sc.nextDouble();
                    System.out.print("Enter max cost: ");
                    double maxCost = sc.nextDouble();
                    sc.nextLine();
                    productService.filterByCostRange(minCost, maxCost).forEach(System.out::println);
                    break;
                case 0:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
