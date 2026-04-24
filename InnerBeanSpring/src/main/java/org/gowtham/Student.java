package org.gowtham;

public class Student {
    private String name;
    private String rollNumber;
    private String mobileNumber;
    private Address address;

    public Student(String name, String rollNumber, String mobileNumber, Address address){
        this.name = name;
        this.rollNumber = rollNumber;
        this.mobileNumber = mobileNumber;
        this.address = address;
    }
    public void displayStudentInfo(){
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Address: " + address.getAddress());
    }
}
