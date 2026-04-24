package org.gowtham.EmployeeSpringJDBC;

import org.gowtham.EmployeeSpringJDBC.modules.Employee;
import org.gowtham.EmployeeSpringJDBC.service.EmployeeService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class EmployeeSpringJdbcApplication {

	public static void main(String[] args) {
	 ApplicationContext context = SpringApplication.run(EmployeeSpringJdbcApplication.class, args);
        Employee employee = context.getBean(Employee.class);
        employee.setEmployeeNumber("2460528");
        employee.setFirstName("Ashwin");
        employee.setLastName("V");
        employee.setEmail("ashwin.v@cognizant.com");
        employee.setMobileNumber("872364875");

        EmployeeService employeeService = context.getBean(EmployeeService.class);
//        employeeService.addEmployee(employee);

        String employeeId = "2460502";
        String firstName = "Gowtham";
        System.out.println(employeeService.getEmployee(employeeId, firstName));
	}

}
