package org.gowtham.SpringJDBCLearn.repository;

import org.gowtham.SpringJDBCLearn.model.Student;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentRowMapper implements RowMapper<Student> {
    @Override
    public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
        Student student = new Student();
        student.setName(rs.getString("name"));
        student.setAge(rs.getInt("age"));
        student.setMobileNumber(rs.getString("mobile_number"));
        return student;
    }
}
