package org.gowtham.SpringJDBCLearn;

import org.gowtham.SpringJDBCLearn.model.Student;
import org.gowtham.SpringJDBCLearn.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringJdbcLearnApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringJdbcLearnApplication.class, args);
        Student student = context.getBean(Student.class);
        student.setRollNumber(101);
        student.setName("Gowtham");
        student.setMarks(80);

        StudentService studentService = context.getBean(StudentService.class);
        studentService.addStudent(student);
	}

}
