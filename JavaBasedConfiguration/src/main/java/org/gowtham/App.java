package org.gowtham;

import org.gowtham.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.awt.*;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        Student stu1 = context.getBean("stu1",Student.class);
        stu1.setAge(20);
        stu1.showStudent();
        stu1.showComputer();
//        stu1.age = 20;

//        System.out.println(stu1.age);

//        Student stu2 = context.getBean("stu1",Student.class);
//        stu2.showStudent();
//        System.out.println(stu2.age);
    }
}
