package org.gowtham;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Desktop implements Computer{
    public void showDevice(){
        System.out.println("I am a Desktop");
    }
}
