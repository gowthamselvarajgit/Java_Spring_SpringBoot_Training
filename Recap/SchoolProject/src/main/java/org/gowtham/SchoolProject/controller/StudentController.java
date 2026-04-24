package org.gowtham.SchoolProject.controller;

import jakarta.validation.Valid;
import org.gowtham.SchoolProject.dto.StudentRequestDTO;
import org.gowtham.SchoolProject.dto.StudentResponseDTO;
import org.gowtham.SchoolProject.service.StudentService;
import org.gowtham.SchoolProject.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private TeacherService teacherService;

    @GetMapping
    public String getAllStudents(Model model){
        List<StudentResponseDTO> studentResponseDTOS = studentService.getAllStudents();
        model.addAttribute("listOfStudents", studentResponseDTOS);
        return "students-list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model){
        model.addAttribute("student", new StudentRequestDTO());
        model.addAttribute("teachers", teacherService.getAllTeachers());
        return "student-form";
    }

    @PostMapping("/add")
    public String addStudent(@Valid @ModelAttribute("student") StudentRequestDTO studentRequestDTO){
        studentService.saveStudent(studentRequestDTO);
        return "redirect:students";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
        return "redirect:students";
    }
}
