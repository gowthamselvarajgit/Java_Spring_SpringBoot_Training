package org.gowtham;

public class Employee {
    private String name;
    private Computer computer;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public void setComputer(Computer computer) {
        this.computer = computer;
    }

    public void showComputer(){
        computer.showDevice();
    }
}
