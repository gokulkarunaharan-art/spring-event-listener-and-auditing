package com.example.spring_event_listener_and_auditing.repository;

import com.example.spring_event_listener_and_auditing.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface StudentRepository extends JpaRepository<Student, UUID> {
}
