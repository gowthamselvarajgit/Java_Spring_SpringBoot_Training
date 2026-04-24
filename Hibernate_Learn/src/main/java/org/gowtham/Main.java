package org.gowtham;

import org.gowtham.one_to_many_many_to_one.StudentSchool;
import org.gowtham.one_to_many_many_to_one.TeacherSchool;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        TeacherSchool teacherSchool1 = new TeacherSchool();

        StudentSchool studentSchool1 = new StudentSchool();
        studentSchool1.setRollNumber(101);
        studentSchool1.setStudentName("Gowtham");
        studentSchool1.setMobileNumber("9345441411");
        studentSchool1.setTeacherSchool(teacherSchool1);

        StudentSchool studentSchool2 = new StudentSchool();
        studentSchool2.setRollNumber(102);
        studentSchool2.setStudentName("Mahima");
        studentSchool2.setMobileNumber("9344677805");
        studentSchool2.setTeacherSchool(teacherSchool1);

        StudentSchool studentSchool3 = new StudentSchool();
        studentSchool3.setRollNumber(103);
        studentSchool3.setStudentName("Shreya");
        studentSchool3.setMobileNumber("9976510228");
        studentSchool3.setTeacherSchool(teacherSchool1);

        teacherSchool1.setEmployeeId(1001);
        teacherSchool1.setTeacherName("Kanchana");
        teacherSchool1.setMobileNumber("7448520704");
        teacherSchool1.setStudentSchool(Arrays.asList(studentSchool1, studentSchool2, studentSchool3));

        SessionFactory sessionFactory = new Configuration()
                .addAnnotatedClass(org.gowtham.one_to_many_many_to_one.StudentSchool.class)
                .addAnnotatedClass(org.gowtham.one_to_many_many_to_one.TeacherSchool.class)
                .configure()
                .buildSessionFactory();

        Session session = sessionFactory.openSession();

//        Student student = session.find(Student.class, 102);
        Transaction transaction = session.beginTransaction();
        session.persist(studentSchool1);
        session.persist(studentSchool2);
        session.persist(studentSchool3);
        session.persist(teacherSchool1);
        transaction.commit();

        session.close();
        sessionFactory.close();
    }
}

//persit
//merge
//remove
//find

//@Transient - > will not save this variable in database
//@Embedable