package com.crio.learning_navigator.service;

import com.crio.learning_navigator.dto.SubjectResponseDTO;
import com.crio.learning_navigator.entity.Subject;
import com.crio.learning_navigator.exception.ResourceNotFoundException;
import com.crio.learning_navigator.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SubjectService {

    @Autowired
    private final SubjectRepository subjectRepository;
    @Autowired
    private final ModelMapper modelMapper;

    private SubjectResponseDTO convertToDto(Subject subject) {
        return modelMapper.map(subject, SubjectResponseDTO.class);
    }

    public SubjectResponseDTO createSubject(String name) {
        Subject subject = new Subject();
        subject.setSubjectName(name);
        Subject savedSubject = subjectRepository.save(subject);
        return convertToDto(savedSubject);
    }

    public SubjectResponseDTO getSubjectById(Long subjectId) {
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with ID: " + subjectId));
        return convertToDto(subject);
    }

    public List<SubjectResponseDTO> getAllSubjects() {
        return subjectRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public void deleteSubject(Long subjectId){
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found with ID: " + subjectId));
        subjectRepository.delete(subject);
    }
}
