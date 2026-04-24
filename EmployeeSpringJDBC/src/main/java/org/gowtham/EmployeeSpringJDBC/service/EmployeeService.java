package org.gowtham.EmployeeSpringJDBC.service;

import org.gowtham.EmployeeSpringJDBC.modules.Employee;
import org.gowtham.EmployeeSpringJDBC.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
    EmployeeRepository employeeRepository;

    @Autowired
    public void setEmployeeRepository(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public void addEmployee(Employee employee){
        employeeRepository.save(employee);
    }

    public Employee getEmployee(String employeeId, String firstName){
        return employeeRepository.find(employeeId, firstName);
    }
}
