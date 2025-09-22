package com.crio.learning_navigator.service;

import com.crio.learning_navigator.dto.StudentResponseDTO;
import com.crio.learning_navigator.entity.Exam;
import com.crio.learning_navigator.entity.Student;
import com.crio.learning_navigator.entity.Subject;
import com.crio.learning_navigator.exception.EnrollmentException;
import com.crio.learning_navigator.exception.ResourceNotFoundException;
import com.crio.learning_navigator.repository.ExamRepository;
import com.crio.learning_navigator.repository.StudentRepository;
import com.crio.learning_navigator.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentService {
    @Autowired
    private final StudentRepository studentRepository;
    @Autowired
    private final SubjectRepository subjectRepository;
    @Autowired
    private final ExamRepository examRepository;
    @Autowired
    private final ModelMapper modelMapper;

    private StudentResponseDTO convertToDto(Student student) {
        return modelMapper.map(student, StudentResponseDTO.class);
    }

    public StudentResponseDTO createStudent(String name) {
        Student student = new Student();
        student.setName(name);
        Student savedStudent = studentRepository.save(student);
        return convertToDto(savedStudent);
    }

    public StudentResponseDTO getStudentById(Long studentId) {
        Student student = studentRepository.findById(studentId).orElseThrow(
                () -> new ResourceNotFoundException("Student not found with ID: " + studentId));
        return convertToDto(student);
    }

    public List<StudentResponseDTO> getAllStudents() {
        return studentRepository.findAll().stream().map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public StudentResponseDTO enrollInSubject(Long studentId, Long subjectId) {
        Student student = studentRepository.findById(studentId).orElseThrow(
                () -> new ResourceNotFoundException("Student not found with ID: " + studentId));
        Subject subject = subjectRepository.findById(subjectId).orElseThrow(
                () -> new ResourceNotFoundException("Subject not found with ID: " + subjectId));

        if (subject.getRegisteredStudents().contains(student)) {
            throw new EnrollmentException(
                    "Student with id: " + student.getId() + " has already enrolled in subject");
        }

        student.getEnrolledSubjects().add(subject);
        Student updatedStudent = studentRepository.save(student);
        return convertToDto(updatedStudent);
    }

    @Transactional
    public StudentResponseDTO enrollInExam(Long studentId, Long examId) {
        Student student = studentRepository.findById(studentId).orElseThrow(
                () -> new ResourceNotFoundException("Student not found with ID: " + studentId));
        Exam exam = examRepository.findById(examId).orElseThrow(
                () -> new ResourceNotFoundException("Exam not found with ID: " + examId));

        // Business Rule: Student must be enrolled in the subject to register for the exam
        if (!student.getEnrolledSubjects().contains(exam.getSubject())) {
            throw new EnrollmentException("Student must be enrolled in subject '"
                    + exam.getSubject().getSubjectName() + "' to register for this exam.");
        }

        if (exam.getEnrolledStudents().contains(student)) {
            throw new EnrollmentException(
                    "Student with id: " + student.getId() + " has already enrolled for this "
                            + "particular exam with id: " + exam.getId());
        }

        student.getEnrolledExams().add(exam);
        Student updatedStudent = studentRepository.save(student);
        return convertToDto(updatedStudent);
    }

    public void deleteStudent(Long studentId) {
        Student student = studentRepository.findById(studentId).orElseThrow(
                () -> new ResourceNotFoundException("Student not found with ID: " + studentId));
        studentRepository.delete(student);
    }
}
