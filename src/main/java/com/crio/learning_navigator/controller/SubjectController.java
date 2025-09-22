package com.crio.learning_navigator.controller;

import com.crio.learning_navigator.dto.NameRequest;
import com.crio.learning_navigator.dto.SubjectResponseDTO;
import com.crio.learning_navigator.service.SubjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subjects")
@RequiredArgsConstructor
public class SubjectController {

    @Autowired
    private final SubjectService subjectService;

    @PostMapping
    public ResponseEntity<SubjectResponseDTO> createSubject(@Valid @RequestBody NameRequest request) {
        return new ResponseEntity<>(subjectService.createSubject(request.getSubjectName()), HttpStatus.CREATED);
    }



    @GetMapping("/{subjectId}")
    public ResponseEntity<SubjectResponseDTO> getSubjectById(@PathVariable Long subjectId) {
        return ResponseEntity.ok(subjectService.getSubjectById(subjectId));
    }

    @GetMapping
    public ResponseEntity<List<SubjectResponseDTO>> getAllSubjects() {
        return ResponseEntity.ok(subjectService.getAllSubjects());
    }

    @DeleteMapping("/{subjectId}")
    public void deleteSubjectById(@PathVariable Long subjectId){
        subjectService.deleteSubject(subjectId);
    }


}
