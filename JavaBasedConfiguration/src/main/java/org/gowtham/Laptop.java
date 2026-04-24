package org.gowtham;

import org.springframework.stereotype.Component;

@Component
public class Laptop implements Computer{
    public void showDevice(){
        System.out.println("I am a Laptop");
    }
}
