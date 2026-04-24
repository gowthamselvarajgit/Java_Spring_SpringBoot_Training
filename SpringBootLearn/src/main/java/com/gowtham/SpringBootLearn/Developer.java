package com.gowtham.SpringBootLearn;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Developer {
    private int age;

    @Autowired
    private Laptop laptop;
    public void code(){
        laptop.showDevice();
    }

}
