package org.gowtham;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("application.xml");
        Employee gowtham = context.getBean("emp1", Employee.class);
        System.out.println("Employee Name: " + gowtham.getName());
        System.out.println("Employee Number: " + gowtham.getEmployeeNumber());
        System.out.println("Mobile Number: " + gowtham.getMobileNumber());
        System.out.println("Device: "+gowtham.getComputer().deviceCaller());
    }
}
