package org.gowtham.EmployeeSpringJDBC.repository;

import org.gowtham.EmployeeSpringJDBC.modules.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeRepository {
    private JdbcTemplate jdbcTemplate;

    @Autowired
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(Employee employee){
        String sql = "insert into employee (employee_number, first_name, last_name, email, mobile_number) values (?,?,?,?,?)";
        jdbcTemplate.update(sql, employee.getEmployeeNumber(), employee.getFirstName(), employee.getLastName(), employee.getEmail(), employee.getMobileNumber());
    }

    public Employee find(String employeeId, String firstName){
        String sql = "select * from employee where employee_number = ? AND first_name = ?";
        return jdbcTemplate.queryForObject(sql, new Object[]{employeeId, firstName}, (rs, rowNum) -> {
           Employee emp = new Employee();
           emp.setEmployeeNumber(rs.getString("employee_number"));
           emp.setFirstName(rs.getString("first_name"));
           emp.setLastName(rs.getString("last_name"));
           emp.setEmail(rs.getString("email"));
           emp.setMobileNumber(rs.getString("mobile_number"));
           return emp;
        });
    }
}
