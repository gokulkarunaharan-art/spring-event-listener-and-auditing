package com.example.spring_event_listener_and_auditing.mapper;

import com.example.spring_event_listener_and_auditing.DTO.StudentDTO;
import com.example.spring_event_listener_and_auditing.model.Student;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface StudentMapper {
    StudentDTO studentToStudentDTO(Student student);
    Student studentDTOToStudent(StudentDTO studentDTO);
}
