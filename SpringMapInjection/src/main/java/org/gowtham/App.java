package org.gowtham;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.time.temporal.Temporal;
import java.util.Collection;
import java.util.Collections;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("application.xml");
        StudentSubjectScore student1 = context.getBean("studentScore1", StudentSubjectScore.class);
        System.out.println("Name: " + student1.getName());
        System.out.println("Marks For Each Subject: " + student1.getSubjectScore());
    }
}
