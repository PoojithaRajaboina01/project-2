package com.example.hibernate_crud;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class MainApp {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        Product p1 = new Product(1,"Laptop","Electronics",55000,10);
        Product p2 = new Product(2,"Mouse","Accessories",500,50);
        Product p3 = new Product(3,"Keyboard","Accessories",800,30);

        session.save(p1);
        session.save(p2);
        session.save(p3);

        tx.commit();

        session.close();

        System.out.println("Products inserted successfully");
    }
}