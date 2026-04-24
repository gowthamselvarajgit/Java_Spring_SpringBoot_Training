package org.gowtham;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 Bean Inheritance without a class, the best example is to think of a "Settings
 Template." Imagine you are building an app where many different services
 (Email, Database, and SMS) all need the same timeout and security level.
 Instead of typing those numbers 3 times, you create a "Template."
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("application.xml");
        EmailService email = context.getBean("myEmail", EmailService.class);
        email.showEmail();
        email.sendEmail();


        DataBaseService db = context.getBean("myDatabase", DataBaseService.class);
        db.showDBName();
        db.connect();
    }
}
