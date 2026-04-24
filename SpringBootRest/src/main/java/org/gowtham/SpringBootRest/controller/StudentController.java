package org.gowtham.SpringBootRest.controller;

import org.gowtham.SpringBootRest.model.Student;
import org.gowtham.SpringBootRest.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@Controller
@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("students")
//    @ResponseBody
    public List<Student> getAllStudents(){
        return studentService.getAllStudents();
    }

    @GetMapping("student/{rollNumber}")
    public Student getStudentById(@PathVariable("rollNumber") int rollNumber){
        return studentService.getStudentById(rollNumber);
    }

    @PostMapping("/student")
    public void addStudent(@RequestBody Student student){
        studentService.addStudent(student);
    }

    @PutMapping("/student")
    public Student updateStudent(@RequestBody Student student){
        studentService.updateStudent(student);
        System.out.println(studentService.getStudentById(student.getRollNumber()));
        return studentService.getStudentById(student.getRollNumber());
    }

    @DeleteMapping("/student/{rollNumber}")
    public void deleteStudent(@PathVariable int rollNumber){
        studentService.deleteStudent(rollNumber);
    }

    @GetMapping("load")
    public String loadData(){
        studentService.load();
        return "Success";
    }
}
