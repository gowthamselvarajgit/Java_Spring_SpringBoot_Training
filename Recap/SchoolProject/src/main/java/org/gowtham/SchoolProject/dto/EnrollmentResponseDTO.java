package org.gowtham.SchoolProject.dto;

import lombok.Data;

@Data
public class EnrollmentResponseDTO {
    private Long id;
    private String studentName;
    private String courseTitle;
    private String grade;
    private String semester;
}
