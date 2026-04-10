package com.example.spring_event_listener_and_auditing.service;


import com.example.spring_event_listener_and_auditing.DTO.StudentDTO;
import com.example.spring_event_listener_and_auditing.mapper.StudentMapper;
import com.example.spring_event_listener_and_auditing.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public List<StudentDTO> getAllStudents() {
        return studentRepository.findAll().stream().map(studentMapper::studentToStudentDTO).toList();
    }

    public StudentDTO saveStudent(StudentDTO studentDTO) {
        return studentMapper.studentToStudentDTO(studentRepository.save(studentMapper.studentDTOToStudent(studentDTO)));
    }
}
