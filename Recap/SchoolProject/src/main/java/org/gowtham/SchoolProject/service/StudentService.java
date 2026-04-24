package org.gowtham.SchoolProject.service;

import org.gowtham.SchoolProject.dto.StudentRequestDTO;
import org.gowtham.SchoolProject.dto.StudentResponseDTO;
import org.gowtham.SchoolProject.model.Student;
import org.gowtham.SchoolProject.model.Teacher;
import org.gowtham.SchoolProject.repository.StudentRepository;
import org.gowtham.SchoolProject.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    public StudentResponseDTO saveStudent(StudentRequestDTO studentRequestDTO){
        Teacher teacher = teacherRepository.findById(studentRequestDTO.getTeacherId())
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        Student student = new Student();
        student.setName(studentRequestDTO.getName());
        student.setEmail(studentRequestDTO.getEmail());
        student.setMentor(teacher);

        Student savedStudent = studentRepository.save(student);
        return convertToResponse(savedStudent);
    }

    public List<StudentResponseDTO> getAllStudents(){
        return studentRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public StudentResponseDTO getStudentById(Long id){
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        return convertToResponse(student);
    }

    public void deleteStudent(Long id){
        studentRepository.deleteById(id);
    }
    private StudentResponseDTO convertToResponse(Student student){
        StudentResponseDTO studentResponseDTO = new StudentResponseDTO();
        studentResponseDTO.setId(student.getId());
        studentResponseDTO.setName(student.getName());
        studentResponseDTO.setEmail(student.getEmail());
        studentResponseDTO.setTeacherName(student.getMentor().getName());
        studentResponseDTO.setTeacherSubject(student.getMentor().getSubject());
        return studentResponseDTO;
    }
}
