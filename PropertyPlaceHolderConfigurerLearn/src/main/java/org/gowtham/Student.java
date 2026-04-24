package org.gowtham;

public class Student {
    private String name;
    private int age;

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void showDetail(){
        System.out.println(name + " " + age);
    }
}
