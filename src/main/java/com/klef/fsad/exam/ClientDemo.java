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
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        // INSERT RECORD
        Transaction tx = session.beginTransaction();

        Course c = new Course();
        c.setName("Java Programming");
        c.setDescription("Core Java Concepts");
        c.setStatus("Active");
        c.setDate(new Date());

        session.save(c);

        tx.commit();
        System.out.println("Course Inserted with ID : " + c.getId());

        // VIEW RECORD BY ID
        Course course = session.get(Course.class, c.getId());

        System.out.println("Course Details");
        System.out.println("ID : " + course.getId());
        System.out.println("Name : " + course.getName());
        System.out.println("Description : " + course.getDescription());
        System.out.println("Status : " + course.getStatus());

        session.close();
        sf.close();
    }
}