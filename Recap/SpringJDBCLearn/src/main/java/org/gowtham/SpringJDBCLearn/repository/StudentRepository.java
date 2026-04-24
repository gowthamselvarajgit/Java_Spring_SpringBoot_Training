package org.gowtham.SpringJDBCLearn.repository;

import org.gowtham.SpringJDBCLearn.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class StudentRepository {
    @Autowired
    JdbcTemplate jdbcTemplate;

    public void save(Student student){
        String sql = "insert into student(rollNumber, name, marks) values (?,?,?)";
        jdbcTemplate.update(sql, student.getRollNumber(), student.getName(), student.getMarks());
    }

    public List<Student> findAll() {
        String sql = "select * from student";
        return jdbcTemplate.query(sql, new RowMapper<Student>() {
            @Override
            public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
                Student student = new Student();
                student.setRollNumber(rs.getInt("roll_number"));
                student.setName(rs.getString("name"));
                student.setMarks(rs.getInt("marks"));
                return student;
            }
        });
    }
}
