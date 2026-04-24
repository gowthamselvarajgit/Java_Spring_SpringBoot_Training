package org.gowtham;

class Animal{

    static {
        System.out.println("In Animal Static");
    }
}

public class InvokeSuperConstructor {

    static{
        System.out.println("In Invoke Static");
    }
    public static void main(String[] args) {
        Animal obj = new Animal();
        Animal obj1 = new Animal();
        System.out.println("In main");
    }
}
