package org.gowtham.config;

import org.gowtham.Computer;
import org.gowtham.Desktop;
import org.gowtham.Laptop;
import org.gowtham.Student;
import org.springframework.context.annotation.*;

import java.awt.*;

@Configuration
@ComponentScan("org.gowtham")
public class AppConfig {

//    @Bean(name = "dups")
//    public Student student1(){
//        return new Student();
//    }



//    @Bean(name = "stu1")
//    @Scope(value = "prototype")
//    public Student student(Computer computer){
//        Student student = new Student();
//        student.setAge(21);
//        student.setComputer(computer);
//        return student;
//    }
//
//    @Bean
//    @Primary
//    public Laptop laptop(){
//        return new Laptop();
//    }
//
//    @Bean
//    public Desktop desktop(){
//        return new Desktop();
//    }

}
