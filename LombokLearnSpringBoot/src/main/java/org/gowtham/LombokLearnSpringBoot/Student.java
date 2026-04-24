package org.gowtham.LombokLearnSpringBoot;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Student {
    private String name;
    private int age;
    private String number;
}
