package org.gowtham.hibernate_recap.service;

import org.gowtham.hibernate_recap.model.Employee;
import org.gowtham.hibernate_recap.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;

    public void addEmployee(Employee employee){
        employeeRepository.save(employee);
    }

}
