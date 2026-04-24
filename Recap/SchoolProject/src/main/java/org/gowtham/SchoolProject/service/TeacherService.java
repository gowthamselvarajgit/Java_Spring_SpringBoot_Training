package org.gowtham.SchoolProject.service;

import org.gowtham.SchoolProject.dto.TeacherRequestDTO;
import org.gowtham.SchoolProject.dto.TeacherResponseDTO;
import org.gowtham.SchoolProject.model.Teacher;
import org.gowtham.SchoolProject.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TeacherService {

    @Autowired
    private TeacherRepository teacherRepository;

    public TeacherResponseDTO saveTeacher(TeacherRequestDTO teacherRequestDTO){
        Teacher teacher = new Teacher();
        teacher.setName(teacherRequestDTO.getName());
        teacher.setSubject(teacherRequestDTO.getSubject());

        Teacher savedTeacher = teacherRepository.save(teacher);
        return convertToResponse(savedTeacher);
    }

    public List<TeacherResponseDTO> getAllTeachers(){
        return teacherRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public TeacherResponseDTO getTeacherById(Long id){
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));
        return convertToResponse(teacher);
    }

    public void deleteTeacher(Long id){
        teacherRepository.deleteById(id);
    }

    private TeacherResponseDTO convertToResponse(Teacher teacher){
        TeacherResponseDTO teacherResponseDTO = new TeacherResponseDTO();
        teacherResponseDTO.setId(teacher.getId());
        teacherResponseDTO.setName(teacher.getName());
        teacherResponseDTO.setSubject(teacher.getSubject());
        return teacherResponseDTO;
    }
}
