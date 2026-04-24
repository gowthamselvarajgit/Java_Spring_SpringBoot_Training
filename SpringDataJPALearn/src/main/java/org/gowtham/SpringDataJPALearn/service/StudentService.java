package org.gowtham.SpringDataJPALearn.service;

import org.gowtham.SpringDataJPALearn.model.Student;
import org.gowtham.SpringDataJPALearn.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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

    public Student findStudentById(int rollNumber){
        return studentRepository.findById(rollNumber).orElseThrow(() -> new RuntimeException("Student not found"));
    }

    public List<Student> findStudentByName(String name){
        return studentRepository.findStudentByName(name);
    }

    public void deleteStudent(int rollNumber){
        studentRepository.deleteById(rollNumber);
    }
}
