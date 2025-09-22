package com.crio.learning_navigator.service;

import com.crio.learning_navigator.dto.ExamResponseDTO;
import com.crio.learning_navigator.entity.Exam;
import com.crio.learning_navigator.entity.Subject;
import com.crio.learning_navigator.exception.ResourceNotFoundException;
import com.crio.learning_navigator.repository.ExamRepository;
import com.crio.learning_navigator.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExamService {

    @Autowired
    private final ExamRepository examRepository;

    @Autowired
    private final SubjectRepository subjectRepository;

    @Autowired
    private final ModelMapper modelMapper;

    private ExamResponseDTO convertToDto(Exam exam) {
        return modelMapper.map(exam, ExamResponseDTO.class);
    }

    public ExamResponseDTO createExam(Long subjectId) {
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with ID: " + subjectId));

        Exam exam = new Exam();
        exam.setExamName(subject.getSubjectName() + " EXAM");
        exam.setSubject(subject);
        Exam savedExam = examRepository.save(exam);
        return convertToDto(savedExam);
    }

    public ExamResponseDTO getExamById(Long examId) {
        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new ResourceNotFoundException("Exam not found with ID: " + examId));
        return convertToDto(exam);
    }

    public List<ExamResponseDTO> getAllExams() {
        return examRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public void deleteExam(Long examId) {
        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new ResourceNotFoundException("Exam not found with ID: " + examId));
        examRepository.delete(exam);
    }
}
