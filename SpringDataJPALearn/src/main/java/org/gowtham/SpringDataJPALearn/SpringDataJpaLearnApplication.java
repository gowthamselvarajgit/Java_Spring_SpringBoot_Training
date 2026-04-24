package org.gowtham.SpringDataJPALearn;

import org.gowtham.SpringDataJPALearn.model.Student;
import org.gowtham.SpringDataJPALearn.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.Optional;

@SpringBootApplication
public class SpringDataJpaLearnApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringDataJpaLearnApplication.class, args);
        Student student1 = context.getBean(Student.class);
        Student student2 = context.getBean(Student.class);
        Student student3 = context.getBean(Student.class);

//        student1.setRollNumber(101);
//        student1.setName("Gowtham");
//        student1.setMarks(99);
//
//        student2.setRollNumber(102);
//        student2.setName("Mahima");
//        student2.setMarks(100);
//
//        student3.setRollNumber(103);
//        student3.setName("Shreya");
//        student3.setMarks(100);
//
        StudentService studentService = context.getBean(StudentService.class);
//        studentService.addStudent(student1);
//        studentService.addStudent(student2);
//        studentService.addStudent(student3);
//
//        System.out.println(studentService.getAllStudents());

//        System.out.println(studentService.findStudentById(101));

//        System.out.println(studentService.findStudentByName("Gowtham"));

        studentService.deleteStudent(101);
	}

}
