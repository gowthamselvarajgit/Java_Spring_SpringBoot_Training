package org.gowtham;

class Student{

    {
        System.out.println("In the Java Instance Block");
    }

    public Student(){
        System.out.println("In the Constructor Block");
    }
}
public class ExecutionOfCode {
    public static void main(String[] args) {
        Student obj = new Student();
    }
}
