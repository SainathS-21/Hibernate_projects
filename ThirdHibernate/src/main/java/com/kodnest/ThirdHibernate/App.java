package com.kodnest.ThirdHibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//    	Hibernate Steps
//    	Step 1 & 2
    	SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    	
//        Step 3
    	Session session = factory.openSession();

//      Step 4
    	Transaction transaction = session.beginTransaction();
    	
//    	Step 5 
//    	Check whether data is present in Db if present then delete
    	
    	Student obj = session.get(Student.class, sc.nextInt());
    	
    	if(obj != null) {
    		session.remove(obj);
    		System.out.println("Student deleted Successfully.");
    	} else {
    		System.out.println("Data is not present.");
    	}
    	
//    	step 6
    	transaction.commit();
    	
    	session.close();
    	factory.close();
    	
    }
}
