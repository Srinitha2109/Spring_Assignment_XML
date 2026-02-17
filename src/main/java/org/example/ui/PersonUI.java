package org.example.ui;

import org.example.entity.Person;
import org.example.service.PersonService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import java.util.List;
import java.util.Scanner;

public class PersonUI {
    public static void main(String[] args) {
        ApplicationContext cxt = new ClassPathXmlApplicationContext("applicationContext.xml");
        PersonService personService = cxt.getBean(PersonService.class);
        Scanner sc = new Scanner(System.in);
        
        while(true) {
            System.out.println("\n1. Add Person\n2. Find All\n3. Find By Id\n4. Find By Name Containing\n5. Sort By First Name Desc\n6. Check If Exists By Id\n0. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            
            switch(choice) {
                case 1:
                    System.out.print("Enter first name: ");
                    String fname = sc.next();
                    System.out.print("Enter last name: ");
                    String lname = sc.next();
                    personService.addPerson(new Person(fname, lname));
                    break;
                case 2:
                    List<Person> persons = personService.findAll();
                    persons.forEach(System.out::println);
                    break;
                case 3:
                    System.out.print("Enter id: ");
                    int id = sc.nextInt();
                    Person person = personService.findById(id);
                    if(person != null) System.out.println(person);
                    break;
                case 4:
                    System.out.print("Enter name: ");
                    Person p = personService.findByNameContaining(sc.next());
                    if(p != null) System.out.println(p);
                    break;
                case 5:
                    personService.findFnameBySortDesc().forEach(System.out::println);
                    break;
                case 6:
                    System.out.print("Enter id: ");
                    int exists = personService.existsById(sc.nextInt());
                    System.out.println(exists > 0 ? "Person exists" : "Person does not exist");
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
