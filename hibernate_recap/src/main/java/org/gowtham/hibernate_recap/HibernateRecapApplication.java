package org.gowtham.hibernate_recap;

import org.gowtham.hibernate_recap.model.Employee;
import org.gowtham.hibernate_recap.model.Laptop;
import org.gowtham.hibernate_recap.service.EmployeeService;
import org.gowtham.hibernate_recap.service.LaptopService;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.Arrays;

@SpringBootApplication
public class HibernateRecapApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(HibernateRecapApplication.class, args);

        Laptop laptop1 = new Laptop();
        laptop1.setBrand("Asus");
        laptop1.setPrice(1000);

        Laptop laptop2 = new Laptop();
        laptop2.setBrand("Mac");
        laptop2.setPrice(10000);

        Employee employee = new Employee();
        employee.setName("Samith");
        employee.setMobileNumber("9876543210");
        employee.setLaptops(Arrays.asList(laptop1,laptop2));


        laptop1.setEmployee(employee);
        laptop2.setEmployee(employee);

        EmployeeService employeeService = context.getBean(EmployeeService.class);
        employeeService.addEmployee(employee);

        LaptopService laptopService = context.getBean(LaptopService.class);
        laptopService.addLaptop(laptop1);
        laptopService.addLaptop(laptop2);
	}

}
