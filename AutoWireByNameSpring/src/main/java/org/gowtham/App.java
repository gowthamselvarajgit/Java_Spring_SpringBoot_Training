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
        Employee employee = context.getBean("employee1", Employee.class);
        System.out.println(employee.getName());
        employee.showComputer();
    }
}
