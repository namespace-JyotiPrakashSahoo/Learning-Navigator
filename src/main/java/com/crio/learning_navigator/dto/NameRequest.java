package com.crio.learning_navigator.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class NameRequest {
    @NotBlank(message = "Name cannot be blank")
    private String subjectName;
}
