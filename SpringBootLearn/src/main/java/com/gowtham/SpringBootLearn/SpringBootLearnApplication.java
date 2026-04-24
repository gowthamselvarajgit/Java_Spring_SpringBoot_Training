package com.gowtham.SpringBootLearn;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringBootLearnApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringBootLearnApplication.class, args);
        Developer obj = context.getBean(Developer.class);
        obj.code();

	}

}
