package com.crio.learning_navigator.dto;

import lombok.Data;
import java.util.Set;

@Data
public class StudentResponseDTO {
    private Long id;
    private String name;
    private Set<SubjectResponseDTO> enrolledSubjects;
    private Set<ExamResponseDTO> enrolledExams;
}
