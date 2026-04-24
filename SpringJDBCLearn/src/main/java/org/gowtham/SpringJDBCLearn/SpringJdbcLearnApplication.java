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
        Student student1 = context.getBean(Student.class);
        student1.setName("Gowtham");
        student1.setAge(21);
        student1.setMobileNumber("9345441411");

        Student student2 = context.getBean(Student.class);
        student2.setName("Mahima");
        student2.setAge(21);
        student2.setMobileNumber("9344677805");

        StudentService studentService = context.getBean(StudentService.class);
        studentService.addStudent(student1);
        studentService.addStudent(student2);

        System.out.println(studentService.getAllStudents());
	}

}
