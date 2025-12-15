package com.kodnest.sevenhibernateproject;

import java.util.ArrayList;
import java.util.List;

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
       Department department = new Department();
       
       Employee employee1 = new Employee("teju@42","56754",department);
       Employee employee2 = new Employee("shekar","76754",department);
       Employee employee3 = new Employee("sharadha","876754",department);
       Employee employee4 = new Employee("vinay","543754",department);
      
       List<Employee> empList= new ArrayList<Employee>();
       empList.add(employee1);
       empList.add(employee2); 
       empList.add(employee3);
       empList.add(employee4);
       
       department.setEmployees(empList);
       
       SessionFactory factory =
               new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

       Session session = factory.openSession();
       Transaction t = session.beginTransaction();

       session.persist(employee1);
       session.persist(employee2);      // FIXED
       session.persist(employee3);      // FIXED
       session.persist(employee4); 
       session.save(department);// FIXED

       t.commit();
       
       session.close();
       factory.close();
   }
}