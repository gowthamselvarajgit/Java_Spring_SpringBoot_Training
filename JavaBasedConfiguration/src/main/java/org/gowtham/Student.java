package org.gowtham;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("stu1")

public class Student {
    private int age ;
    private Computer computer;
    public Student(){
        System.out.println("I am in the Constructor");
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Autowired
    public void setComputer(Computer computer) {
        this.computer = computer;
    }

    public void showComputer(){
        computer.showDevice();
    }

    public void showStudent(){
        System.out.println("I am a Student");
    }
}
