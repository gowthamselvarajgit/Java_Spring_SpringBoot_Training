package org.gowtham.SchoolProject.dto;

import lombok.Data;

@Data
public class StudentResponseDTO {

    private Long id;
    private String name;
    private String email;
    private String teacherName;
    private String teacherSubject;
}
