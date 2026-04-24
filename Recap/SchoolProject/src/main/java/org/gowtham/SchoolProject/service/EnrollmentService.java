package org.gowtham.SchoolProject.service;

import org.gowtham.SchoolProject.dto.EnrollementRequestDTO;
import org.gowtham.SchoolProject.dto.EnrollmentResponseDTO;
import org.gowtham.SchoolProject.model.Course;
import org.gowtham.SchoolProject.model.Enrollment;
import org.gowtham.SchoolProject.model.Student;
import org.gowtham.SchoolProject.repository.CourseRepository;
import org.gowtham.SchoolProject.repository.EnrollmentRepository;
import org.gowtham.SchoolProject.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    public EnrollmentResponseDTO saveEnrollment(EnrollementRequestDTO enrollementRequestDTO){
        Student student = studentRepository.findById(enrollementRequestDTO.getStudentId())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Course course = courseRepository.findById(enrollementRequestDTO.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found"));

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setGrade(enrollementRequestDTO.getGrade());
        enrollment.setSemester(enrollment.getSemester());

          Enrollment savedEnrollment = enrollmentRepository.save(enrollment);
          return convertToResponse(savedEnrollment);
    }

    public List<EnrollmentResponseDTO> getAllEnrollments(){
        return enrollmentRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public EnrollmentResponseDTO getEnrollmentById(Long id){
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));
        return convertToResponse(enrollment);
    }

    public void deleteEnrollment(Long id){
        enrollmentRepository.deleteById(id);
    }

    private EnrollmentResponseDTO convertToResponse(Enrollment enrollment){
        EnrollmentResponseDTO enrollmentResponseDTO = new EnrollmentResponseDTO();
        enrollmentResponseDTO.setId(enrollment.getId());
        enrollmentResponseDTO.setStudentName(enrollment.getStudent().getName());
        enrollmentResponseDTO.setCourseTitle(enrollment.getCourse().getTitle());
        enrollmentResponseDTO.setGrade(enrollment.getGrade());
        enrollmentResponseDTO.setSemester(enrollment.getSemester());
        return enrollmentResponseDTO;

    }

}
