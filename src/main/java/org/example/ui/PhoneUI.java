package org.example.ui;

import org.example.entity.Phone;
import org.example.service.PhoneService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import java.util.List;
import java.util.Scanner;

public class PhoneUI {
    public static void main(String[] args) {
        ApplicationContext cxt = new ClassPathXmlApplicationContext("applicationContext.xml");
        PhoneService phoneService = cxt.getBean(PhoneService.class);
        Scanner sc = new Scanner(System.in);
        
        while(true) {
            System.out.println("\n1. Add Phone\n2. Find All\n3. Find By Id\n4. Delete By Id\n5. Sort By Name Desc order\n6. Sort By Cost desc order\n7. Sort By Brand desc order\n8. Sort By Purchase Date desc order\n9. Filter By Brand \n10. Filter By Name\n0. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            
            switch(choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.next();
                    System.out.print("Enter brand: ");
                    String brand = sc.next();
                    System.out.print("Enter cost: ");
                    double cost = sc.nextDouble();
                    System.out.print("Enter purchase date: ");
                    String date = sc.next();
                    phoneService.addPhone(new Phone(0, name, brand, cost, date));
                    break;
                case 2:
                    List<Phone> phones = phoneService.findAll();
                    phones.forEach(System.out::println);
                    break;
                case 3:
                    System.out.print("Enter id: ");
                    int id = sc.nextInt();
                    Phone phone = phoneService.findPhoneById(id);
                    if(phone != null) System.out.println(phone);
                    break;
                case 4:
                    System.out.print("Enter id: ");
                    phoneService.deletePhoneById(sc.nextInt());
                    break;
                case 5:
                    phoneService.sortByNameDesc().forEach(System.out::println);
                    break;
                case 6:
                    phoneService.sortByCostDesc().forEach(System.out::println);
                    break;
                case 7:
                    phoneService.sortByBrandDesc().forEach(System.out::println);
                    break;
                case 8:
                    phoneService.sortByPurchasedDate().forEach(System.out::println);
                    break;
                case 9:
                    System.out.print("Enter brand: ");
                    phoneService.filterByBrand(sc.next()).forEach(System.out::println);
                    break;
                case 10:
                    System.out.print("Enter name: ");
                    phoneService.filterByName(sc.next()).forEach(System.out::println);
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
