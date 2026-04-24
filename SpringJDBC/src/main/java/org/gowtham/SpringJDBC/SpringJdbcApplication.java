package org.gowtham.SpringJDBC;

import org.gowtham.SpringJDBC.model.Student;
import org.gowtham.SpringJDBC.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class SpringJdbcApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringJdbcApplication.class, args);
        Student student1 = context.getBean(Student.class);
        student1.setRollNo(104);
        student1.setName("Selvaraj");
        student1.setMarks(90);

        StudentService studentService = context.getBean(StudentService.class);
        studentService.addStudent(student1);

        List<Student> students = studentService.getStudents();
        System.out.println(students);
	}
}
