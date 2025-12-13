package com.kodnest.FourthHibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	Scanner sc = new Scanner(System.in);
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        
        Session session = factory.openSession();
        
        Transaction transaction = session.beginTransaction();
        
        System.out.println("Enter the ID to update the email and name");
         Student obj = session.get(Student.class, sc.nextInt());
        
         if(obj != null) {
        	 System.out.println("Enter new name:\n");
        	 String name = sc.next();
        	 System.out.println("Enter new Email:");
        	 String email = sc.next();
        	 obj.setName(name);
        	 obj.setEmail(email);
        	 session.persist(obj);
        	 System.out.println("Updated Successfully.");
         } else {
        	 System.out.println("Data not present.");
         }
         
         transaction.commit();
         session.close();
         factory.close();
         sc.close();
    }
}
