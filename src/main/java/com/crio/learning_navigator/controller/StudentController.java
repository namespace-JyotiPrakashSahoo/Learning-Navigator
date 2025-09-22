package com.crio.learning_navigator.controller;

import com.crio.learning_navigator.dto.StudentResponseDTO;
import com.crio.learning_navigator.service.StudentService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    @Autowired
    private final StudentService studentService;

    @PostMapping
    public ResponseEntity<StudentResponseDTO> createStudent(@Valid @RequestBody @NotNull Map<String, String> request) {
        String studentName = request.get("name");
        return new ResponseEntity<>(studentService.createStudent(studentName), HttpStatus.CREATED);
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<StudentResponseDTO> getStudentById(@PathVariable Long studentId) {
        return ResponseEntity.ok(studentService.getStudentById(studentId));
    }

    @GetMapping
    public ResponseEntity<List<StudentResponseDTO>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @PostMapping("/{studentId}/subjects/{subjectId}")
    public ResponseEntity<StudentResponseDTO> enrollInSubject(@PathVariable Long studentId, @PathVariable Long subjectId) {
        return ResponseEntity.ok(studentService.enrollInSubject(studentId, subjectId));
    }

    @PostMapping("/{studentId}/exams/{examId}")
    public ResponseEntity<StudentResponseDTO> enrollInExam(@PathVariable Long studentId, @PathVariable Long examId) {
        return ResponseEntity.ok(studentService.enrollInExam(studentId, examId));
    }

    @DeleteMapping("/{studentId}")
    public void deleteStudentById(@PathVariable Long studentId) {
        studentService.deleteStudent(studentId);
    }
}
