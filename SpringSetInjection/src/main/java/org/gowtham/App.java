package org.gowtham;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("application.xml");
        Teacher teacher = context.getBean("teacher1", Teacher.class);
        System.out.println("Teacher Name: " + teacher.getName());
        System.out.println("Student Mobile Number: " + teacher.getStudentMobileNumber());

    }
}
