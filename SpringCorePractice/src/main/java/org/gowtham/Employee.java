package org.gowtham;

public class Employee {
    private String name;
    private String employeeNumber;
    private String mobileNumber;
    private Computer computer;

    public void setName(String name){
        this.name = name;
    }
    public void setEmployeeNumber(String employeeNumber){
        this.employeeNumber = employeeNumber;
    }
    public void setMobileNumber(String mobileNumber){
        this.mobileNumber = mobileNumber;
    }
    public void setComputer(Computer computer){
        this.computer = computer;
    }

    public String getName(){
        return name;
    }
    public String getEmployeeNumber(){
        return employeeNumber;
    }
    public String getMobileNumber(){
        return mobileNumber;
    }
    public Computer getComputer(){
        return computer; // return the Computer object
    }
}
