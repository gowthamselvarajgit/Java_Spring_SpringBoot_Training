package org.gowtham.SchoolProject.service;

import org.gowtham.SchoolProject.dto.CourseRequestDTO;
import org.gowtham.SchoolProject.dto.CourseResponseDTO;
import org.gowtham.SchoolProject.model.Course;
import org.gowtham.SchoolProject.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    public CourseResponseDTO saveCourse(CourseRequestDTO courseRequestDTO){
        Course course = new Course();
        course.setTitle(courseRequestDTO.getTitle());
        course.setDescription(courseRequestDTO.getDescription());

        Course savedCourse = courseRepository.save(course);
        return convertToResponse(savedCourse);
    }

    public List<CourseResponseDTO> getAllCourses(){
        return courseRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public CourseResponseDTO getCourseById(Long id){
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        return convertToResponse(course);
    }

    public void deleteCourse(Long id){
        courseRepository.deleteById(id);
    }

    public CourseResponseDTO convertToResponse(Course course){
        CourseResponseDTO courseResponseDTO = new CourseResponseDTO();
        courseResponseDTO.setId(course.getId());
        courseResponseDTO.setTitle(course.getTitle());
        courseResponseDTO.setDescription(course.getDescription());
        return courseResponseDTO;
    }
}
