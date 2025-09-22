package com.crio.learning_navigator.controller;

import com.crio.learning_navigator.dto.ExamResponseDTO;
import com.crio.learning_navigator.service.ExamService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/exams")
@RequiredArgsConstructor
public class ExamController {

    @Autowired
    private final ExamService examService;

    // Corrected the path from the prompt to be more RESTful
    @PostMapping("/subjects/{subjectId}")
    public ResponseEntity<ExamResponseDTO> createExam(@PathVariable Long subjectId) {
        return new ResponseEntity<>(examService.createExam(subjectId), HttpStatus.CREATED);
    }

    @GetMapping("/{examId}")
    public ResponseEntity<ExamResponseDTO> getExamById(@PathVariable Long examId) {
        return ResponseEntity.ok(examService.getExamById(examId));
    }

    @GetMapping
    public ResponseEntity<List<ExamResponseDTO>> getAllExams() {
        return ResponseEntity.ok(examService.getAllExams());
    }

    @DeleteMapping("/{examId}")
    public void deleteExamById(@PathVariable Long examId) {
        examService.deleteExam(examId);
    }
}
