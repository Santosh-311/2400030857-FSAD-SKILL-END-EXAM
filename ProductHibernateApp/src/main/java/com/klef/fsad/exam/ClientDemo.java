package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory sessionFactory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        insertProduct(sessionFactory);

        updateProduct(sessionFactory, 1, "Updated Laptop", "Out of Stock");

        sessionFactory.close();
    }

    public static void insertProduct(SessionFactory sessionFactory) 
    {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        Product product = new Product(
                "Laptop",
                "Gaming Laptop with high performance",
                new Date(),
                "Available",
                85000.00,
                10
        );

        session.persist(product);

        transaction.commit();
        session.close();

        System.out.println("Product Inserted Successfully");
        System.out.println("Generated Product ID: " + product.getId());
    }

    public static void updateProduct(SessionFactory sessionFactory, int id, String name, String status) 
    {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        Product product = session.get(Product.class, id);

        if (product != null) 
        {
            product.setName(name);
            product.setStatus(status);

            session.merge(product);

            System.out.println("Product Updated Successfully");
        } 
        else 
        {
            System.out.println("Product Not Found with ID: " + id);
        }

        transaction.commit();
        session.close();
    }
}
