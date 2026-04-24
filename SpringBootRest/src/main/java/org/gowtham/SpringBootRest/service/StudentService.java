package org.gowtham.SpringBootRest.service;

import org.gowtham.SpringBootRest.model.Student;
import org.gowtham.SpringBootRest.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepository studentRepository;

    public void addStudent(Student student){
        studentRepository.save(student);
    }

    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }

    public Student getStudentById(int rollNumber){
        return studentRepository.findById(rollNumber).orElseThrow(()-> new RuntimeException("Student not found"));
    }

    public void updateStudent(Student student){
        studentRepository.save(student);
    }

    public void deleteStudent(int rollNumber){
        studentRepository.deleteById(rollNumber);
    }

    public void load(){
            List<Student> students = new ArrayList<>(Arrays.asList(
            new Student(101, "Gowtham", "9345441411"),
            new Student(102, "Mahima", "9344677805"),
            new Student(103, "Shreya", "9488954026")
            ));

            studentRepository.saveAll(students);
    }
}
