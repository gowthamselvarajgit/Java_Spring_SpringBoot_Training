package org.gowtham.SpringJDBCLearn.repository;

import org.gowtham.SpringJDBCLearn.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepository {

    JdbcTemplate jdbcTemplate;

    @Autowired
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(Student student){
        String sql = "INSERT INTO students (name, age, mobile_number) VALUES (?,?,?)";
        jdbcTemplate.update(sql, student.getName(), student.getAge(), student.getMobileNumber());
    }

    public List<Student> findAll(){
        String sql = "SELECT * FROM students";
        return jdbcTemplate.query(sql, new StudentRowMapper());
    }
}
