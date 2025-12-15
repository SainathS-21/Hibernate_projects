package com.kodnest.EmployeeManagementSystem;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {

    static SessionFactory factory =
            new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Management System");

        while (true) {
            System.out.println("\nPress 1 -> Add Employee");
            System.out.println("Press 2 -> Get Employee");
            System.out.println("Press 3 -> Delete Employee");
            System.out.println("Press 4 -> Update Employee");
            System.out.println("Press 0 -> Exit");

            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    addEmployee();
                    break;

                case 2:
                    getEmployee();
                    break;

                case 3:
                    deleteEmployee();
                    break;

                case 4:
                    updateEmployee();
                    break;

                case 0:
                    factory.close();
                    sc.close();
                    System.out.println("Thanks for using EMS.. Tata Bye Bye");
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public static void addEmployee() {
        // Hibernate save logic
    	Session session = factory.openSession();
    	Transaction transaction = session.beginTransaction();
    	
    	System.out.println("Enter Employee Name, Salary and Email");
    	Employee employee = new Employee(sc.next(), sc.nextInt(), sc.next());
    	
    	session.persist(employee);
    	transaction.commit();
    	session.close();
    }

    public static void getEmployee() {
        // Hibernate fetch logic
    	Session session = factory.openSession();
    	Transaction transaction = session.beginTransaction();
    	System.out.println("Enter Employee ID");
    	int id = sc.nextInt();
    	Employee obj = session.get(Employee.class, id);
    	if(obj != null) {
    		System.out.println(obj);
    	} else {
    		System.out.println("Employee with id: " + id + " does not exist please tr again");
    	}
    	transaction.commit();
    	session.close();
    }

    public static void deleteEmployee() {
        // Hibernate delete logic
    	Session session = factory.openSession();
    	Transaction transaction = session.beginTransaction();
    	System.out.println("Enter Employee ID");
    	int id = sc.nextInt();
    	Employee obj = session.get(Employee.class, id);
    	if(obj != null) {
    		
    		session.remove(obj);
    		System.out.println("Employee with id: "  + id + " deleted successfully.");
    	} else {
    		System.out.println("Employee with id: " + id + " does not exist please tr again");
    	}
    	transaction.commit();
    	session.close();
    }

    public static void updateEmployee() {
        // Hibernate update logic
    	Session session = factory.openSession();
    	Transaction transaction = session.beginTransaction();
    	System.out.println("Enter Employee ID");
    	int id = sc.nextInt();
    	Employee obj = session.get(Employee.class, id);
    	if(obj != null) {
    		System.out.println("Enter new Name, Salary and Email");
    		obj.setName(sc.next());
    		obj.setSalary(sc.nextInt());
    		obj.setEmail(sc.next());
    		session.persist(obj);
    		System.out.println("Employee updated sucessfully.");
    	} else {
    		System.out.println("Employee with id: " + id + " does not exist please tr again");
    	}
    	transaction.commit();
    	session.close();
    }
}
