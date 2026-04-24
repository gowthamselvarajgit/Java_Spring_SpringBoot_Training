package org.gowtham;

import org.gowtham.model.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Student student1 = new Student();
        student1.setRollNumber(103);
        student1.setName("Ash");

        SessionFactory sessionFactory = new Configuration()
                .addAnnotatedClass(org.gowtham.model.Student.class)
                .configure()
                .buildSessionFactory();

        Session session = sessionFactory.openSession();

        Transaction transaction = session.beginTransaction();
        session.persist(student1);
        transaction.commit();

        session.close();
        sessionFactory.close();
    }
}