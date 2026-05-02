package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Movie m1 = new Movie(1, "Pushpa 2", "2025-12-05", "Released", "Telugu", 4.5);
        Movie m2 = new Movie(2, "Salaar", "2024-01-12", "Released", "Telugu", 4.3);
        Movie m3 = new Movie(3, "Kalki", "2024-06-27", "Released", "Telugu", 4.6);

        session.persist(m1);
        session.persist(m2);
        session.persist(m3);

        tx.commit();

        System.out.println("Movie records inserted successfully");

        // II. Update Name and Status based on ID using HQL positional parameters
        Transaction tx2 = session.beginTransaction();

        Query query = session.createQuery(
                "update Movie set name = ?1, status = ?2 where id = ?3"
        );

        query.setParameter(1, "Pushpa 2 Reloaded");
        query.setParameter(2, "Blockbuster");
        query.setParameter(3, 1);

        int result = query.executeUpdate();

        tx2.commit();

        System.out.println(result + " record updated successfully");

        session.close();
        sf.close();
    }
}