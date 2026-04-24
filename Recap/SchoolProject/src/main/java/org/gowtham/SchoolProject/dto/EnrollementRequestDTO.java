package org.gowtham.SchoolProject.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class EnrollementRequestDTO {

    @NotNull(message = "Student ID is required")
    private Long studentId;

    @NotNull(message = "Course ID is required")
    private Long courseId;

    private String grade;
    private String semester;
}
