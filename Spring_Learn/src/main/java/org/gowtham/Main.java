package org.gowtham;

import org.gowtham.model.Birthday;
import org.gowtham.model.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("application.xml");
        Birthday birthday = context.getBean("info", Birthday.class);
        birthday.show();

        Student s1 = context.getBean("student", Student.class);
        String rollNumber = s1.getRoll();
        String name = s1.getName();


        System.out.println("Roll Number" + rollNumber);
        System.out.println("Name: " + name);
    }
}