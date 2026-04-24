package org.gowtham.LombokLearnSpringBoot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class LombokLearnSpringBootApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(LombokLearnSpringBootApplication.class, args);
        Student student = context.getBean(Student.class);

	}

}
